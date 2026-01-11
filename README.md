# Spring Boot Multi-Module 템플릿 프로젝트

Docker로 빌드 가능한 Spring Boot 멀티모듈 템플릿 프로젝트입니다.  
**클린 아키텍처**와 **도메인 주도 설계(DDD)** 원칙을 따르며, 의존성 역류가 발생하지 않도록 설계되었습니다.

## 📋 목차

- [프로젝트 구조](#-프로젝트-구조)
- [모듈 설명](#-모듈-설명)
- [기술 스택](#-기술-스택)
- [시작하기](#-시작하기)
- [환경별 실행](#-환경별-실행)
- [API 명세](#-api-명세)
- [JPA vs MyBatis 선택](#-jpa-vs-mybatis-선택)

---

## 🏗 프로젝트 구조

```
springboot-template/
├── 📁 support/                 # 공통 유틸리티 모듈
│   └── src/main/java/
│       └── com.example.support/
│           ├── exception/      # 공통 예외 (BusinessException, ErrorCode)
│           └── util/           # 유틸리티 (DateTimeUtils, StringUtils)
│
├── 📁 domain/                  # 도메인 모듈
│   └── src/main/java/
│       └── com.example.domain/
│           ├── common/entity/  # 공통 엔티티 (BaseEntity)
│           └── user/           # 사용자 도메인
│               ├── entity/     # User, UserStatus
│               └── repository/ # UserRepository (인터페이스)
│
├── 📁 application/             # 애플리케이션 모듈
│   └── src/main/java/
│       └── com.example.application/
│           └── user/
│               ├── dto/        # CreateUserCommand, UserResponse
│               └── service/    # UserService
│
├── 📁 infrastructure/          # 인프라스트럭처 모듈
│   └── src/main/java/
│       └── com.example.infrastructure/
│           ├── config/         # JpaConfig, MyBatisConfig
│           └── persistence/
│               ├── jpa/        # JPA + QueryDSL 구현체
│               └── mybatis/    # MyBatis 구현체
│
├── 📁 api/                     # API 모듈 (Spring Boot 진입점)
│   └── src/main/
│       ├── java/.../api/
│       │   ├── controller/     # UserController, HealthController
│       │   └── advice/         # GlobalExceptionHandler
│       └── resources/
│           ├── application.yml
│           ├── application-local.yml
│           ├── application-dev.yml
│           └── application-prod.yml
│
├── 📄 build.gradle.kts         # 루트 빌드 설정
├── 📄 settings.gradle.kts      # 멀티모듈 설정
├── 📄 Dockerfile               # Docker 빌드 파일
├── 📄 docker-compose.yml       # Docker Compose 설정
└── 📄 README.md                # 프로젝트 문서
```

---

## 📦 모듈 설명

### 의존성 구조

```
api → infrastructure → application → domain → support
```

| 모듈 | 설명 | 의존성 |
|------|------|--------|
| **support** | 공통 유틸리티, 예외 클래스 | 없음 (최하위) |
| **domain** | 도메인 엔티티, 리포지토리 인터페이스 | support |
| **application** | 유스케이스, DTO, 애플리케이션 서비스 | domain |
| **infrastructure** | JPA/MyBatis/QueryDSL 구현체 | application |
| **api** | REST API, Spring Boot 진입점 | infrastructure |

> ⚠️ **중요**: 의존성은 반드시 위 방향으로만 흘러야 합니다. 역방향 의존성은 허용되지 않습니다.

---

## 🛠 기술 스택

| 분류 | 기술 | 버전 |
|------|------|------|
| **Language** | Java | 21 |
| **Framework** | Spring Boot | 3.3.5 |
| **Build Tool** | Gradle (Kotlin DSL) | 8.x |
| **ORM** | JPA (Hibernate) + QueryDSL | 6.x / 5.1.0 |
| **SQL Mapper** | MyBatis | 3.0.3 |
| **Database** | H2 (로컬) / MySQL / PostgreSQL | - |
| **Container** | Docker | - |

---

## 🚀 시작하기

### 필수 요구사항

- **Java 21** 이상
- **Gradle 8.x** (Wrapper 포함)
- **Docker** (선택사항)

### 프로젝트 빌드

```bash
# 전체 빌드
./gradlew clean build

# 테스트 제외 빌드
./gradlew clean build -x test

# QueryDSL Q클래스 생성
./gradlew :infrastructure:compileJava
```

### 로컬 실행

```bash
# 로컬 환경 (H2 인메모리 DB)
./gradlew :api:bootRun --args='--spring.profiles.active=local'
```

애플리케이션 접속: http://localhost:8080

H2 콘솔 접속: http://localhost:8080/h2-console  
- JDBC URL: `jdbc:h2:mem:localdb`
- User: `sa`
- Password: (비밀번호 없음)

---

## 🌍 환경별 실행

### 로컬 환경 (Local)

```bash
./gradlew :api:bootRun --args='--spring.profiles.active=local'
```

- H2 인메모리 데이터베이스 사용
- 애플리케이션 재시작 시 데이터 초기화
- SQL 로깅 활성화

### 개발 환경 (Dev)

```bash
# 환경변수 설정
export DB_URL=jdbc:mysql://localhost:3306/dev_db
export DB_USERNAME=dev_user
export DB_PASSWORD=dev_password

./gradlew :api:bootRun --args='--spring.profiles.active=dev'
```

### 운영 환경 (Prod)

```bash
java -jar api/build/libs/springboot-template-0.0.1-SNAPSHOT.jar \
    --spring.profiles.active=prod \
    --DB_URL=jdbc:mysql://prod-db:3306/proddb \
    --DB_USERNAME=prod_user \
    --DB_PASSWORD=prod_password
```

### Docker 실행

```bash
# Docker 이미지 빌드
docker build -t springboot-template:latest .

# 컨테이너 실행
docker run -d -p 8080:8080 \
    -e SPRING_PROFILES_ACTIVE=prod \
    -e DB_URL=jdbc:mysql://db:3306/proddb \
    -e DB_USERNAME=user \
    -e DB_PASSWORD=password \
    springboot-template:latest

# Docker Compose 실행
docker-compose up -d
```

---

## 📡 API 명세

### 헬스체크

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/health` | 기본 헬스체크 |
| GET | `/health/detail` | 상세 헬스체크 |

### 사용자 API

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/api/users` | 전체 사용자 조회 |
| GET | `/api/users/active` | 활성 사용자 조회 |
| GET | `/api/users/{id}` | 사용자 단건 조회 |
| POST | `/api/users` | 사용자 생성 |
| PUT | `/api/users/{id}` | 사용자 수정 |
| DELETE | `/api/users/{id}` | 사용자 삭제 (Soft) |
| PATCH | `/api/users/{id}/activate` | 사용자 활성화 |
| PATCH | `/api/users/{id}/deactivate` | 사용자 비활성화 |

### 요청/응답 예시

```bash
# 사용자 생성
curl -X POST http://localhost:8080/api/users \
    -H "Content-Type: application/json" \
    -d '{
        "email": "test@example.com",
        "name": "홍길동",
        "password": "password123"
    }'

# 응답
{
    "id": 1,
    "email": "test@example.com",
    "name": "홍길동",
    "status": "ACTIVE",
    "createdAt": "2024-01-15 10:30:00",
    "updatedAt": "2024-01-15 10:30:00"
}
```

---

## 🔄 JPA vs MyBatis 선택

`application.yml`에서 `persistence.type` 설정으로 선택할 수 있습니다.

### JPA 사용 (기본값)

```yaml
persistence:
  type: jpa
```

- Spring Data JPA + Hibernate
- QueryDSL로 동적 쿼리 지원
- 엔티티 기반 개발

### MyBatis 사용

```yaml
persistence:
  type: mybatis
```

- SQL 직접 작성
- XML 매퍼 파일 사용 (resources/mapper/)
- 복잡한 쿼리에 유리

---

## 📝 라이선스

이 프로젝트는 내부 템플릿으로 사용됩니다.
