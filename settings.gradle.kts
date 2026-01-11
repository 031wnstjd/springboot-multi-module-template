/**
 * ========================================
 * Gradle 멀티모듈 설정 파일
 * ========================================
 * 
 * 이 파일은 멀티모듈 프로젝트의 구조를 정의합니다.
 * 각 모듈은 독립적인 빌드 단위로 관리됩니다.
 * 
 * 모듈 의존성 방향:
 * api → infrastructure → application → domain → support
 * 
 * 주의: 의존성 역류가 발생하지 않도록 설계되어 있습니다.
 */

rootProject.name = "springboot-template"

// 서브모듈 포함
include(
    "support",       // 공통 유틸리티 모듈
    "domain",        // 도메인 모듈
    "application",   // 애플리케이션 모듈
    "infrastructure", // 인프라스트럭처 모듈
    "api"            // API 모듈 (Spring Boot 진입점)
)
