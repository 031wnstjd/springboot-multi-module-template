package com.example.domain.user.entity;

import com.example.domain.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * ========================================
 * 사용자 도메인 엔티티
 * ========================================
 * 
 * 애플리케이션의 사용자 정보를 나타내는 핵심 도메인 엔티티입니다.
 * 
 * 테이블 구조:
 * - id: 고유 식별자 (BaseEntity에서 상속)
 * - email: 이메일 (유니크)
 * - name: 사용자 이름
 * - password: 암호화된 비밀번호
 * - status: 사용자 상태 (ACTIVE, INACTIVE, DELETED)
 * - created_at: 생성 일시 (BaseEntity에서 상속)
 * - updated_at: 수정 일시 (BaseEntity에서 상속)
 * 
 * 도메인 규칙:
 * - 이메일은 중복될 수 없음
 * - 비밀번호는 반드시 암호화되어 저장되어야 함
 * - 삭제 시 물리적 삭제가 아닌 상태 변경 (Soft Delete)
 */
@Entity
@Table(name = "users")
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    /**
     * 사용자 이메일
     * 로그인 ID로 사용되며, 유니크 제약조건 적용
     */
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    /**
     * 사용자 이름
     */
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    /**
     * 암호화된 비밀번호
     * 반드시 암호화된 상태로 저장해야 함
     */
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    /**
     * 사용자 상태
     * 기본값: ACTIVE
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private UserStatus status = UserStatus.ACTIVE;

    // ========================================
    // 도메인 비즈니스 로직
    // ========================================

    /**
     * 사용자 정보 수정
     * 
     * @param name 변경할 이름
     */
    public void updateName(String name) {
        this.name = name;
    }

    /**
     * 비밀번호 변경
     * 
     * @param encodedPassword 암호화된 새 비밀번호
     */
    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    /**
     * 사용자 활성화
     */
    public void activate() {
        this.status = UserStatus.ACTIVE;
    }

    /**
     * 사용자 비활성화
     */
    public void deactivate() {
        this.status = UserStatus.INACTIVE;
    }

    /**
     * 사용자 삭제 (Soft Delete)
     * 실제 데이터는 삭제하지 않고 상태만 변경
     */
    public void delete() {
        this.status = UserStatus.DELETED;
    }

    /**
     * 활성 상태인지 확인
     * 
     * @return 활성 상태면 true
     */
    public boolean isActive() {
        return this.status == UserStatus.ACTIVE;
    }
}
