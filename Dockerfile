# ========================================
# Spring Boot Multi-Stage Dockerfile
# ========================================
# 이 Dockerfile은 멀티스테이지 빌드를 사용하여 최적화된 Docker 이미지를 생성합니다.
# 
# 빌드 방법:
#   docker build -t springboot-template:latest .
# 
# 실행 방법:
#   docker run -d -p 8080:8080 -e SPRING_PROFILES_ACTIVE=prod springboot-template:latest

# ========================================
# Stage 1: Build Stage
# ========================================
# Gradle을 사용하여 애플리케이션을 빌드합니다.
FROM eclipse-temurin:21-jdk AS builder

# 작업 디렉토리 설정
WORKDIR /app

# Gradle Wrapper 복사 (캐시 활용을 위해 먼저 복사)
COPY gradlew .
COPY gradle gradle

# 빌드 파일 복사 (의존성 캐시를 위해 소스 전 복사)
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle.properties .

# 각 모듈의 빌드 파일 복사
COPY support/build.gradle.kts support/
COPY domain/build.gradle.kts domain/
COPY application/build.gradle.kts application/
COPY infrastructure/build.gradle.kts infrastructure/
COPY api/build.gradle.kts api/

# 의존성 다운로드 (캐시 레이어)
RUN chmod +x ./gradlew && ./gradlew dependencies --no-daemon || true

# 소스 코드 복사
COPY support/src support/src
COPY domain/src domain/src
COPY application/src application/src
COPY infrastructure/src infrastructure/src
COPY api/src api/src

# 애플리케이션 빌드
RUN ./gradlew :api:bootJar --no-daemon -x test

# ========================================
# Stage 2: Runtime Stage
# ========================================
# 경량화된 JRE 이미지 사용
FROM eclipse-temurin:21-jre

# 메타데이터
LABEL maintainer="your-team@example.com"
LABEL description="Spring Boot Multi-Module Template"
LABEL version="0.0.1-SNAPSHOT"

# 보안: 비루트 사용자 생성
RUN groupadd -r appgroup && useradd -r -g appgroup appuser

# 작업 디렉토리 설정
WORKDIR /app

# 빌드된 JAR 파일 복사
COPY --from=builder /app/api/build/libs/*.jar app.jar

# 소유권 변경
RUN chown -R appuser:appgroup /app

# 비루트 사용자로 실행
USER appuser

# 포트 노출
EXPOSE 8080

# 헬스체크
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8080/health || exit 1

# JVM 옵션 설정
ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC -XX:MaxGCPauseMillis=200"

# 애플리케이션 실행
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
