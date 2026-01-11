/**
 * ========================================
 * Support 모듈 빌드 설정
 * ========================================
 * 
 * 이 모듈은 프로젝트 전체에서 사용되는 공통 유틸리티를 제공합니다.
 * 
 * 특징:
 * - 다른 모듈에 의존하지 않는 독립적인 모듈
 * - 순수 Java 유틸리티 클래스 제공
 * - 공통 예외 클래스 정의
 * - 커스텀 어노테이션 제공
 * 
 * 의존성: 없음 (최상위 기반 모듈)
 */

plugins {
    `java-library`
}

dependencies {
    // Jakarta Validation API (Bean Validation)
    api("jakarta.validation:jakarta.validation-api")
    
    // Apache Commons 유틸리티
    implementation("org.apache.commons:commons-lang3:3.14.0")
}
