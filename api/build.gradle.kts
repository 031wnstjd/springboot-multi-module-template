/**
 * ========================================
 * API 모듈 빌드 설정
 * ========================================
 * 
 * 이 모듈은 Spring Boot 애플리케이션의 진입점입니다.
 * REST API 엔드포인트와 웹 관련 설정을 담당합니다.
 * 
 * 특징:
 * - Spring Boot 메인 클래스 포함
 * - REST 컨트롤러 정의
 * - 전역 예외 처리
 * - 환경별 설정 (local, dev, prod)
 * 
 * 의존성:
 * - infrastructure: 기술 구현체 (JPA, MyBatis 등)
 * - application: 애플리케이션 서비스
 * - domain: 도메인 엔티티
 * - support: 공통 유틸리티
 * 
 * 이 모듈만 Spring Boot 플러그인이 적용됩니다.
 */

plugins {
    id("org.springframework.boot")
}

dependencies {
    // Infrastructure 모듈 의존성 (모든 하위 모듈 포함됨)
    implementation(project(":infrastructure"))
    
    // Spring Boot Web Starter
    implementation("org.springframework.boot:spring-boot-starter-web")
    
    // Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // Actuator (모니터링)
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    
    // Configuration Processor (application.yml 자동완성)
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
    
    // Test 의존성
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

// 실행 가능한 JAR 생성
tasks.bootJar {
    archiveBaseName.set("springboot-template")
    archiveVersion.set("0.0.1-SNAPSHOT")
}
