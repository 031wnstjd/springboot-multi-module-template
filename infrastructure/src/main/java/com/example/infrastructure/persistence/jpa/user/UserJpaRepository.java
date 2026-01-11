package com.example.infrastructure.persistence.jpa.user;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * ========================================
 * 사용자 JPA 리포지토리
 * ========================================
 * 
 * Spring Data JPA를 사용한 사용자 리포지토리 인터페이스입니다.
 * JpaRepository를 상속하여 기본 CRUD 메서드를 자동으로 제공받습니다.
 * 
 * 메서드 네이밍 규칙:
 * - findBy[필드명]: 필드 값으로 조회
 * - existsBy[필드명]: 존재 여부 확인
 * - countBy[필드명]: 개수 조회
 * 
 * 주의사항:
 * - 이 인터페이스는 직접 사용하지 않고, UserRepositoryAdapter를 통해 사용합니다.
 * - 도메인 모듈은 이 인터페이스를 알지 못합니다 (DIP 원칙).
 * 
 * @see UserRepositoryAdapter
 */
public interface UserJpaRepository extends JpaRepository<User, Long> {

    /**
     * 이메일로 사용자 조회
     * 
     * @param email 조회할 이메일
     * @return 사용자 Optional
     */
    Optional<User> findByEmail(String email);

    /**
     * 상태별 사용자 조회
     * 
     * @param status 사용자 상태
     * @return 해당 상태의 사용자 목록
     */
    List<User> findByStatus(UserStatus status);

    /**
     * 이메일 존재 여부 확인
     * 
     * @param email 확인할 이메일
     * @return 존재하면 true
     */
    boolean existsByEmail(String email);
}
