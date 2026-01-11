package com.example.support.exception;

/**
 * ========================================
 * 비즈니스 예외 클래스
 * ========================================
 * 
 * 애플리케이션에서 발생하는 비즈니스 로직 관련 예외의 기본 클래스입니다.
 * RuntimeException을 상속하여 Unchecked Exception으로 처리됩니다.
 * 
 * 사용 예시:
 * {@code
 *   // ErrorCode만 사용
 *   throw new BusinessException(ErrorCode.USER_NOT_FOUND);
 *   
 *   // 추가 메시지와 함께 사용
 *   throw new BusinessException(ErrorCode.USER_NOT_FOUND, "ID: " + userId);
 *   
 *   // 원인 예외와 함께 사용
 *   throw new BusinessException(ErrorCode.INTERNAL_SERVER_ERROR, e);
 * }
 * 
 * API 응답 시:
 * - GlobalExceptionHandler에서 이 예외를 캐치하여 일관된 에러 응답 생성
 */
public class BusinessException extends RuntimeException {

    /** 직렬화 버전 UID */
    private static final long serialVersionUID = 1L;

    /** 에러 코드 */
    private final ErrorCode errorCode;

    /**
     * ErrorCode로 예외 생성
     * 
     * @param errorCode 에러 코드
     */
    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    /**
     * ErrorCode와 추가 메시지로 예외 생성
     * 
     * @param errorCode 에러 코드
     * @param message   추가 메시지
     */
    public BusinessException(ErrorCode errorCode, String message) {
        super(errorCode.getMessage() + " " + message);
        this.errorCode = errorCode;
    }

    /**
     * ErrorCode와 원인 예외로 예외 생성
     * 
     * @param errorCode 에러 코드
     * @param cause     원인 예외
     */
    public BusinessException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    /**
     * 에러 코드 반환
     * 
     * @return 에러 코드
     */
    public ErrorCode getErrorCode() {
        return errorCode;
    }

    /**
     * 에러 코드 문자열 반환
     * 
     * @return 에러 코드 문자열 (예: "U001")
     */
    public String getCode() {
        return errorCode.getCode();
    }
}
