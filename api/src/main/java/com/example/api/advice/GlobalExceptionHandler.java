package com.example.api.advice;

import com.example.support.exception.BusinessException;
import com.example.support.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ========================================
 * 전역 예외 처리 핸들러
 * ========================================
 * 
 * 애플리케이션에서 발생하는 모든 예외를 일관된 형식으로 처리합니다.
 * 
 * 처리하는 예외:
 * - BusinessException: 비즈니스 로직 예외 (400)
 * - MethodArgumentNotValidException: 유효성 검증 실패 (400)
 * - Exception: 예상치 못한 예외 (500)
 * 
 * 응답 형식:
 * {
 *   "timestamp": "2024-01-15T10:30:00",
 *   "status": 400,
 *   "error": "Bad Request",
 *   "code": "U001",
 *   "message": "사용자를 찾을 수 없습니다.",
 *   "path": "/api/users/1"
 * }
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ========================================
    // 비즈니스 예외 처리
    // ========================================

    /**
     * BusinessException 처리
     * 
     * 정의된 비즈니스 규칙 위반 시 발생하는 예외를 처리합니다.
     * 
     * @param ex BusinessException
     * @return 에러 응답
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessException(BusinessException ex) {
        log.warn("BusinessException 발생: code={}, message={}", ex.getCode(), ex.getMessage());
        
        Map<String, Object> errorResponse = createErrorResponse(
                HttpStatus.BAD_REQUEST,
                ex.getCode(),
                ex.getMessage()
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    // ========================================
    // 유효성 검증 예외 처리
    // ========================================

    /**
     * 유효성 검증 실패 예외 처리
     * 
     * @RequestBody의 @Valid 검증 실패 시 발생하는 예외를 처리합니다.
     * 각 필드의 검증 실패 메시지를 모아서 반환합니다.
     * 
     * @param ex MethodArgumentNotValidException
     * @return 에러 응답 (필드별 에러 메시지 포함)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {
        
        // 필드별 에러 메시지 추출
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        
        // 필드별 상세 에러 정보
        Map<String, String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "Invalid value",
                        (existing, replacement) -> existing // 중복 키 처리
                ));
        
        log.warn("유효성 검증 실패: {}", fieldErrors);
        
        Map<String, Object> errorResponse = createErrorResponse(
                HttpStatus.BAD_REQUEST,
                ErrorCode.INVALID_REQUEST.getCode(),
                errorMessage
        );
        errorResponse.put("fieldErrors", fieldErrors);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    // ========================================
    // 기타 예외 처리
    // ========================================

    /**
     * 기타 예외 처리
     * 
     * 예상치 못한 예외를 처리합니다.
     * 클라이언트에게는 일반적인 에러 메시지만 반환하고,
     * 상세 내용은 로그에 기록합니다.
     * 
     * @param ex Exception
     * @return 에러 응답
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {
        log.error("예상치 못한 예외 발생", ex);
        
        Map<String, Object> errorResponse = createErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorCode.INTERNAL_SERVER_ERROR.getCode(),
                ErrorCode.INTERNAL_SERVER_ERROR.getMessage()
        );
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    // ========================================
    // 유틸리티 메서드
    // ========================================

    /**
     * 에러 응답 생성
     * 
     * @param status  HTTP 상태
     * @param code    에러 코드
     * @param message 에러 메시지
     * @return 에러 응답 맵
     */
    private Map<String, Object> createErrorResponse(HttpStatus status, String code, String message) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now().toString());
        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("code", code);
        errorResponse.put("message", message);
        return errorResponse;
    }
}
