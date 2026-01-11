package com.example.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

/**
 * ========================================
 * Spring Boot 메인 애플리케이션 클래스
 * ========================================
 * 
 * 애플리케이션의 진입점입니다.
 * Spring Boot 자동 설정과 컴포넌트 스캔을 담당합니다.
 * 
 * 스캔 범위:
 * - 컴포넌트: com.example 패키지 전체
 * - 엔티티: com.example.domain 패키지
 * 
 * 실행 방법:
 * {@code
 *   # 로컬 환경
 *   ./gradlew :api:bootRun --args='--spring.profiles.active=local'
 *   
 *   # 개발 환경
 *   ./gradlew :api:bootRun --args='--spring.profiles.active=dev'
 *   
 *   # 운영 환경
 *   java -jar api.jar --spring.profiles.active=prod
 * }
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.example")
@EntityScan(basePackages = "com.example.domain")
public class ApiApplication {

    /**
     * 애플리케이션 진입점
     * 
     * @param args 커맨드 라인 인자
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiApplication.class, args);
    }
}
