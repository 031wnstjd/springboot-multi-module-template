package com.example.support.exception;

/**
 * ========================================
 * 에러 코드 열거형
 * ========================================
 * 
 * 애플리케이션에서 발생하는 모든 에러의 코드를 정의합니다.
 * 각 에러 코드는 고유한 코드 값과 기본 메시지를 가집니다.
 * 
 * 사용 예시:
 * {@code
 *   throw new BusinessException(ErrorCode.USER_NOT_FOUND);
 * }
 * 
 * 새로운 에러 코드 추가 시:
 * 1. 적절한 카테고리 섹션에 새 코드 추가
 * 2. 코드 형식: [카테고리][순번] (예: U001, S001)
 * 3. 명확한 메시지 작성
 */
public enum ErrorCode {

    // ========================================
    // 공통 에러 (C: Common)
    // ========================================

    /** 내부 서버 에러 - 예상치 못한 에러 발생 시 */
    INTERNAL_SERVER_ERROR("C001", "내부 서버 에러가 발생했습니다."),

    /** 잘못된 요청 - 클라이언트 요청이 유효하지 않을 때 */
    INVALID_REQUEST("C002", "잘못된 요청입니다."),

    /** 리소스를 찾을 수 없음 */
    RESOURCE_NOT_FOUND("C003", "요청한 리소스를 찾을 수 없습니다."),

    /** 접근 권한 없음 */
    ACCESS_DENIED("C004", "접근 권한이 없습니다."),

    // ========================================
    // 사용자 관련 에러 (U: User)
    // ========================================

    /** 사용자를 찾을 수 없음 */
    USER_NOT_FOUND("U001", "사용자를 찾을 수 없습니다."),

    /** 이미 존재하는 이메일 */
    USER_EMAIL_DUPLICATED("U002", "이미 사용 중인 이메일입니다."),

    /** 잘못된 비밀번호 */
    USER_INVALID_PASSWORD("U003", "비밀번호가 일치하지 않습니다."),

    // ========================================
    // 인증 관련 에러 (A: Auth)
    // ========================================

    /** 인증 실패 */
    AUTH_FAILED("A001", "인증에 실패했습니다."),

    /** 토큰 만료 */
    TOKEN_EXPIRED("A002", "토큰이 만료되었습니다."),

    /** 유효하지 않은 토큰 */
    TOKEN_INVALID("A003", "유효하지 않은 토큰입니다.");

    // ========================================
    // 필드 및 생성자
    // ========================================

    /** 에러 코드 (예: U001) */
    private final String code;

    /** 에러 메시지 */
    private final String message;

    /**
     * ErrorCode 생성자
     * 
     * @param code    에러 코드
     * @param message 에러 메시지
     */
    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 에러 코드 반환
     * 
     * @return 에러 코드 문자열
     */
    public String getCode() {
        return code;
    }

    /**
     * 에러 메시지 반환
     * 
     * @return 에러 메시지 문자열
     */
    public String getMessage() {
        return message;
    }
}
