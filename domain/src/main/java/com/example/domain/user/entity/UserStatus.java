package com.example.domain.user.entity;

/**
 * ========================================
 * 사용자 상태 열거형
 * ========================================
 * 
 * 사용자의 계정 상태를 나타냅니다.
 * 
 * 상태 전이:
 * - ACTIVE ↔ INACTIVE (토글 가능)
 * - ACTIVE, INACTIVE → DELETED (삭제는 단방향)
 * - DELETED 상태에서는 다른 상태로 전이 불가 (관리자 개입 필요)
 */
public enum UserStatus {

    /**
     * 활성 상태
     * - 정상적으로 서비스 이용 가능
     * - 로그인 가능
     */
    ACTIVE("활성"),

    /**
     * 비활성 상태
     * - 일시적으로 서비스 이용 중단
     * - 로그인 불가, 관리자 또는 본인이 다시 활성화 가능
     */
    INACTIVE("비활성"),

    /**
     * 삭제 상태 (Soft Delete)
     * - 논리적 삭제 처리됨
     * - 데이터는 DB에 유지되나 서비스에서 조회 불가
     * - 복구는 관리자만 가능
     */
    DELETED("삭제됨");

    /** 상태 설명 (한글) */
    private final String description;

    /**
     * UserStatus 생성자
     * 
     * @param description 상태 설명
     */
    UserStatus(String description) {
        this.description = description;
    }

    /**
     * 상태 설명 반환
     * 
     * @return 상태 설명 문자열
     */
    public String getDescription() {
        return description;
    }
}
