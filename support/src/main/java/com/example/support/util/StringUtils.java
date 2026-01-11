package com.example.support.util;

import java.util.UUID;
import java.util.regex.Pattern;

/**
 * ========================================
 * 문자열 유틸리티 클래스
 * ========================================
 * 
 * 문자열 처리 관련 공통 유틸리티 메서드를 제공합니다.
 * Apache Commons Lang3의 StringUtils와 함께 사용할 수 있습니다.
 * 
 * 사용 예시:
 * {@code
 *   boolean valid = StringUtils.isValidEmail("test@example.com");
 *   String masked = StringUtils.maskEmail("test@example.com");
 *   String uuid = StringUtils.generateUUID();
 * }
 */
public final class StringUtils {

    // ========================================
    // 정규표현식 패턴 상수
    // ========================================

    /** 이메일 정규표현식 패턴 */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    /** 휴대폰 번호 정규표현식 패턴 (한국) */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^01[016789]\\d{7,8}$");

    /**
     * 인스턴스 생성 방지
     */
    private StringUtils() {
        throw new UnsupportedOperationException("유틸리티 클래스는 인스턴스화할 수 없습니다.");
    }

    // ========================================
    // 검증 메서드
    // ========================================

    /**
     * 문자열이 null이거나 비어있는지 확인
     * 
     * @param str 검사할 문자열
     * @return null이거나 비어있으면 true
     */
    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    /**
     * 문자열이 null이거나 공백만 있는지 확인
     * 
     * @param str 검사할 문자열
     * @return null이거나 공백만 있으면 true
     */
    public static boolean isBlank(String str) {
        return str == null || str.isBlank();
    }

    /**
     * 문자열이 null이 아니고 내용이 있는지 확인
     * 
     * @param str 검사할 문자열
     * @return 내용이 있으면 true
     */
    public static boolean hasText(String str) {
        return str != null && !str.isBlank();
    }

    /**
     * 유효한 이메일 형식인지 확인
     * 
     * @param email 검사할 이메일
     * @return 유효한 이메일이면 true
     */
    public static boolean isValidEmail(String email) {
        if (isBlank(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 유효한 휴대폰 번호인지 확인 (한국)
     * 
     * @param phone 검사할 전화번호 (하이픈 제외)
     * @return 유효한 전화번호면 true
     */
    public static boolean isValidPhone(String phone) {
        if (isBlank(phone)) {
            return false;
        }
        // 하이픈 제거 후 검증
        String cleaned = phone.replaceAll("-", "");
        return PHONE_PATTERN.matcher(cleaned).matches();
    }

    // ========================================
    // 변환 메서드
    // ========================================

    /**
     * null을 빈 문자열로 변환
     * 
     * @param str 변환할 문자열
     * @return null이면 빈 문자열, 아니면 원본
     */
    public static String nullToEmpty(String str) {
        return str == null ? "" : str;
    }

    /**
     * 빈 문자열을 null로 변환
     * 
     * @param str 변환할 문자열
     * @return 비어있으면 null, 아니면 원본
     */
    public static String emptyToNull(String str) {
        return isEmpty(str) ? null : str;
    }

    /**
     * 문자열 좌우 공백 제거 (null-safe)
     * 
     * @param str 처리할 문자열
     * @return 공백 제거된 문자열 또는 null
     */
    public static String trimToNull(String str) {
        if (str == null) {
            return null;
        }
        String trimmed = str.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    // ========================================
    // 마스킹 메서드
    // ========================================

    /**
     * 이메일 마스킹 처리
     * 예: "test@example.com" → "te**@example.com"
     * 
     * @param email 마스킹할 이메일
     * @return 마스킹된 이메일
     */
    public static String maskEmail(String email) {
        if (isBlank(email) || !email.contains("@")) {
            return email;
        }

        String[] parts = email.split("@");
        String localPart = parts[0];
        String domainPart = parts[1];

        if (localPart.length() <= 2) {
            return localPart.charAt(0) + "*@" + domainPart;
        }

        return localPart.substring(0, 2) +
                "*".repeat(localPart.length() - 2) +
                "@" + domainPart;
    }

    /**
     * 전화번호 마스킹 처리
     * 예: "01012345678" → "010****5678"
     * 
     * @param phone 마스킹할 전화번호
     * @return 마스킹된 전화번호
     */
    public static String maskPhone(String phone) {
        if (isBlank(phone)) {
            return phone;
        }

        String cleaned = phone.replaceAll("-", "");

        if (cleaned.length() < 7) {
            return phone;
        }

        return cleaned.substring(0, 3) +
                "****" +
                cleaned.substring(cleaned.length() - 4);
    }

    // ========================================
    // 생성 메서드
    // ========================================

    /**
     * UUID 생성 (하이픈 포함)
     * 
     * @return 생성된 UUID 문자열
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * UUID 생성 (하이픈 제외)
     * 
     * @return 생성된 UUID 문자열 (32자)
     */
    public static String generateUUIDWithoutHyphen() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
