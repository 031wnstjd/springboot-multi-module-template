/**
 * ========================================
 * Spring Boot 멀티모듈 템플릿 프로젝트
 * ========================================
 * 
 * 이 파일은 루트 프로젝트의 Gradle 빌드 설정입니다.
 * 모든 서브모듈에 공통으로 적용되는 설정을 정의합니다.
 * 
 * 프로젝트 구조:
 * - support: 공통 유틸리티 (의존성 없음)
 * - domain: 도메인 엔티티 및 리포지토리 인터페이스
 * - application: 유스케이스 및 애플리케이션 서비스
 * - infrastructure: 기술 구현체 (JPA, MyBatis, QueryDSL)
 * - api: REST API 및 Spring Boot 진입점
 */

plugins {
    java
    id("org.springframework.boot") version "3.3.5" apply false
    id("io.spring.dependency-management") version "1.1.6" apply false
}

// 모든 프로젝트에 적용되는 설정
allprojects {
    group = "com.example"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

// 서브프로젝트에 적용되는 설정
subprojects {
    apply(plugin = "java")
    apply(plugin = "io.spring.dependency-management")

    // Java 21 버전 설정
    java {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    // Spring Boot BOM 의존성 관리
    the<io.spring.gradle.dependencymanagement.dsl.DependencyManagementExtension>().apply {
        imports {
            mavenBom("org.springframework.boot:spring-boot-dependencies:3.3.5")
        }
    }

    // 모든 서브프로젝트 공통 의존성
    dependencies {
        // Lombok - 보일러플레이트 코드 제거
        "compileOnly"("org.projectlombok:lombok")
        "annotationProcessor"("org.projectlombok:lombok")
        
        // 테스트 의존성
        "testImplementation"("org.springframework.boot:spring-boot-starter-test")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
    }

    // 테스트 설정
    tasks.withType<Test> {
        useJUnitPlatform()
    }

    // 인코딩 설정
    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
}
