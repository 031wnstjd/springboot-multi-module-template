package com.example.domain.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * ========================================
 * 기본 엔티티 추상 클래스
 * ========================================
 * 
 * 모든 도메인 엔티티의 기본 클래스입니다.
 * 공통 필드(ID, 생성일시, 수정일시)를 제공합니다.
 * 
 * 사용 예시:
 * {@code
 *   @Entity
 *   @Table(name = "users")
 *   public class User extends BaseEntity {
 *       private String name;
 *       private String email;
 *   }
 * }
 * 
 * 주의사항:
 * - JPA Auditing이 활성화되어야 생성/수정일시가 자동으로 설정됩니다.
 * - @EntityListeners(AuditingEntityListener.class) 필요
 */
@Getter
@SuperBuilder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    /**
     * 엔티티 고유 식별자
     * 자동 증가(IDENTITY) 전략 사용
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 엔티티 생성 일시
     * JPA Auditing에 의해 자동 설정됨
     * 한번 설정되면 변경 불가 (updatable = false)
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * 엔티티 마지막 수정 일시
     * JPA Auditing에 의해 자동 설정됨
     * 엔티티 수정 시마다 갱신됨
     */
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
