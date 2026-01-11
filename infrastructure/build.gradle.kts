/**
 * ========================================
 * Infrastructure 모듈 빌드 설정
 * ========================================
 * 
 * 이 모듈은 기술적 구현체를 담당합니다.
 * 도메인 계층의 인터페이스를 실제로 구현합니다.
 * 
 * 지원 기술:
 * - JPA: Spring Data JPA + Hibernate
 * - QueryDSL: 타입 안전한 동적 쿼리
 * - MyBatis: SQL 매핑 프레임워크
 * 
 * 의존성:
 * - application: 애플리케이션 서비스 사용
 * - domain: 도메인 엔티티 및 리포지토리 인터페이스
 * - support: 공통 유틸리티 (전이적 의존성)
 * 
 * 선택적 사용:
 * - application.yml에서 persistence.type 설정으로 JPA/MyBatis 선택
 * - JPA 사용 시 QueryDSL 자동 활성화
 */

plugins {
    `java-library`
}

// QueryDSL 설정
val querydslVersion = "5.1.0"

dependencies {
    // Application 모듈 의존성 (domain, support 포함됨)
    api(project(":application"))
    
    // ========================================
    // JPA + QueryDSL 관련 의존성
    // ========================================
    
    // Spring Data JPA
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    
    // QueryDSL JPA (Jakarta 버전)
    implementation("com.querydsl:querydsl-jpa:${querydslVersion}:jakarta")
    
    // QueryDSL APT (어노테이션 프로세서)
    annotationProcessor("com.querydsl:querydsl-apt:${querydslVersion}:jakarta")
    annotationProcessor("jakarta.annotation:jakarta.annotation-api")
    annotationProcessor("jakarta.persistence:jakarta.persistence-api")
    
    // ========================================
    // MyBatis 관련 의존성
    // ========================================
    
    // MyBatis Spring Boot Starter
    implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:3.0.3")
    
    // ========================================
    // 데이터베이스 드라이버
    // ========================================
    
    // H2 Database (로컬/테스트용)
    runtimeOnly("com.h2database:h2")
    
    // MySQL Driver
    runtimeOnly("com.mysql:mysql-connector-j")
    
    // PostgreSQL Driver
    runtimeOnly("org.postgresql:postgresql")
}

// QueryDSL Q클래스 생성 위치 설정
sourceSets {
    main {
        java {
            srcDir("build/generated/sources/annotationProcessor/java/main")
        }
    }
}

// Clean 태스크 시 생성된 Q클래스 삭제
tasks.named("clean") {
    doLast {
        file("build/generated").deleteRecursively()
    }
}
