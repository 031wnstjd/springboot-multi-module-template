/**
 * ========================================
 * Domain 모듈 빌드 설정
 * ========================================
 * 
 * 이 모듈은 핵심 도메인 로직을 담당합니다.
 * 
 * 특징:
 * - 순수한 도메인 엔티티와 비즈니스 로직 포함
 * - 리포지토리 인터페이스 정의 (구현체는 infrastructure에서)
 * - 도메인 서비스 포함 가능
 * - QueryDSL Q클래스 생성 (infrastructure에서 사용)
 * 
 * 의존성:
 * - support: 공통 유틸리티 사용
 * 
 * 주의사항:
 * - 이 모듈은 infrastructure나 api 모듈에 의존하면 안 됩니다.
 * - JPA 어노테이션만 사용하고, Spring 관련 의존성은 최소화합니다.
 */

plugins {
    `java-library`
}

// QueryDSL 버전 설정
val querydslVersion = "5.1.0"

dependencies {
    // Support 모듈 의존성
    api(project(":support"))
    
    // JPA API (구현체 없이 어노테이션만 사용)
    api("jakarta.persistence:jakarta.persistence-api")
    
    // Spring Data Commons (Repository 인터페이스용)
    api("org.springframework.data:spring-data-commons")
    
    // Spring Data JPA (AuditingEntityListener 사용)
    implementation("org.springframework.data:spring-data-jpa")
    
    // QueryDSL - Q클래스 생성을 위한 의존성
    api("com.querydsl:querydsl-jpa:${querydslVersion}:jakarta")
    annotationProcessor("com.querydsl:querydsl-apt:${querydslVersion}:jakarta")
    annotationProcessor("jakarta.annotation:jakarta.annotation-api")
    annotationProcessor("jakarta.persistence:jakarta.persistence-api")
}

// QueryDSL Q클래스 생성 위치 설정
sourceSets {
    main {
        java {
            srcDir("build/generated/sources/annotationProcessor/java/main")
        }
    }
}
