/**
 * ========================================
 * Application 모듈 빌드 설정
 * ========================================
 * 
 * 이 모듈은 애플리케이션 유스케이스(비즈니스 로직)를 담당합니다.
 * 
 * 특징:
 * - 도메인 모듈의 엔티티와 리포지토리 사용
 * - DTO(Data Transfer Object) 정의
 * - 애플리케이션 서비스 (유스케이스 구현)
 * - 트랜잭션 경계 설정
 * 
 * 의존성:
 * - domain: 도메인 엔티티 및 리포지토리 인터페이스 사용
 * - support: 공통 유틸리티 사용 (domain을 통해 전이적으로 포함)
 * 
 * 주의사항:
 * - infrastructure나 api 모듈에 의존하면 안 됩니다.
 * - 외부 기술(JPA 구현체, DB 등)에 직접 의존하지 않습니다.
 */

plugins {
    `java-library`
}

dependencies {
    // Domain 모듈 의존성 (support 포함됨)
    api(project(":domain"))
    
    // Spring Transaction (트랜잭션 어노테이션용)
    implementation("org.springframework:spring-tx")
    
    // Spring Context (Service 어노테이션용)
    implementation("org.springframework:spring-context")
}
