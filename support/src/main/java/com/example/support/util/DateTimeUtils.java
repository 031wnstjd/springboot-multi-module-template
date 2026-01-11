package com.example.support.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * ========================================
 * 날짜/시간 유틸리티 클래스
 * ========================================
 * 
 * 날짜 및 시간 관련 공통 유틸리티 메서드를 제공합니다.
 * 모든 메서드는 static으로 제공되며, 인스턴스 생성이 불가능합니다.
 * 
 * 사용 예시:
 * {@code
 *   String formatted = DateTimeUtils.formatDateTime(LocalDateTime.now());
 *   LocalDateTime parsed = DateTimeUtils.parseDateTime("2024-01-15 10:30:00");
 *   long days = DateTimeUtils.daysBetween(startDate, endDate);
 * }
 */
public final class DateTimeUtils {

    // ========================================
    // 날짜/시간 포맷 상수
    // ========================================

    /** 기본 날짜 포맷 (yyyy-MM-dd) */
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

    /** 기본 날짜시간 포맷 (yyyy-MM-dd HH:mm:ss) */
    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /** ISO 날짜시간 포맷 */
    public static final String ISO_DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    /** 기본 날짜 포매터 */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT);

    /** 기본 날짜시간 포매터 */
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern(DEFAULT_DATETIME_FORMAT);

    /**
     * 인스턴스 생성 방지
     */
    private DateTimeUtils() {
        throw new UnsupportedOperationException("유틸리티 클래스는 인스턴스화할 수 없습니다.");
    }

    // ========================================
    // 포맷팅 메서드
    // ========================================

    /**
     * LocalDate를 기본 포맷 문자열로 변환
     * 
     * @param date 변환할 날짜
     * @return 포맷팅된 날짜 문자열 (yyyy-MM-dd)
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.format(DATE_FORMATTER);
    }

    /**
     * LocalDateTime을 기본 포맷 문자열로 변환
     * 
     * @param dateTime 변환할 날짜시간
     * @return 포맷팅된 날짜시간 문자열 (yyyy-MM-dd HH:mm:ss)
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(DATETIME_FORMATTER);
    }

    /**
     * LocalDateTime을 지정된 포맷 문자열로 변환
     * 
     * @param dateTime 변환할 날짜시간
     * @param pattern  포맷 패턴
     * @return 포맷팅된 날짜시간 문자열
     */
    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        if (dateTime == null || pattern == null) {
            return null;
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    // ========================================
    // 파싱 메서드
    // ========================================

    /**
     * 문자열을 LocalDate로 파싱
     * 
     * @param dateStr 날짜 문자열 (yyyy-MM-dd)
     * @return 파싱된 LocalDate
     */
    public static LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            return null;
        }
        return LocalDate.parse(dateStr, DATE_FORMATTER);
    }

    /**
     * 문자열을 LocalDateTime으로 파싱
     * 
     * @param dateTimeStr 날짜시간 문자열 (yyyy-MM-dd HH:mm:ss)
     * @return 파싱된 LocalDateTime
     */
    public static LocalDateTime parseDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(dateTimeStr, DATETIME_FORMATTER);
    }

    // ========================================
    // 계산 메서드
    // ========================================

    /**
     * 두 날짜 사이의 일수 계산
     * 
     * @param startDate 시작 날짜
     * @param endDate   종료 날짜
     * @return 두 날짜 사이의 일수 (종료일 - 시작일)
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * 두 날짜시간 사이의 시간 계산
     * 
     * @param startDateTime 시작 날짜시간
     * @param endDateTime   종료 날짜시간
     * @return 두 날짜시간 사이의 시간
     */
    public static long hoursBetween(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            return 0;
        }
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }

    // ========================================
    // 현재 시간 관련 메서드
    // ========================================

    /**
     * 현재 날짜 반환
     * 
     * @return 현재 LocalDate
     */
    public static LocalDate today() {
        return LocalDate.now();
    }

    /**
     * 현재 날짜시간 반환
     * 
     * @return 현재 LocalDateTime
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    /**
     * 오늘 시작 시간 (00:00:00) 반환
     * 
     * @return 오늘 00:00:00의 LocalDateTime
     */
    public static LocalDateTime startOfToday() {
        return LocalDate.now().atStartOfDay();
    }

    /**
     * 오늘 종료 시간 (23:59:59) 반환
     * 
     * @return 오늘 23:59:59의 LocalDateTime
     */
    public static LocalDateTime endOfToday() {
        return LocalDate.now().atTime(23, 59, 59);
    }
}
