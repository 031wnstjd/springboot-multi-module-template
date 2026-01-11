package com.example.domain.user.repository;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;

import java.util.List;
import java.util.Optional;

/**
 * ========================================
 * 사용자 리포지토리 인터페이스
 * ========================================
 * 
 * 사용자 도메인의 영속성 계층 인터페이스입니다.
 * 구현체는 infrastructure 모듈에서 제공됩니다.
 * 
 * 설계 원칙:
 * - 도메인 모듈은 이 인터페이스만 알고 있음
 * - 실제 구현(JPA, MyBatis 등)은 infrastructure에서 결정
 * - DIP(의존성 역전 원칙) 적용
 * 
 * 구현체:
 * - JPA: UserJpaRepository + UserRepositoryAdapter
 * - MyBatis: UserMapper + UserMyBatisAdapter
 */
public interface UserRepository {

    // ========================================
    // 기본 CRUD 메서드
    // ========================================

    /**
     * 사용자 저장
     * 신규 사용자 생성 또는 기존 사용자 수정에 사용
     * 
     * @param user 저장할 사용자 엔티티
     * @return 저장된 사용자 엔티티 (ID 포함)
     */
    User save(User user);

    /**
     * ID로 사용자 조회
     * 
     * @param id 사용자 ID
     * @return 사용자 Optional
     */
    Optional<User> findById(Long id);

    /**
     * 이메일로 사용자 조회
     * 
     * @param email 사용자 이메일
     * @return 사용자 Optional
     */
    Optional<User> findByEmail(String email);

    /**
     * 모든 사용자 조회
     * 
     * @return 사용자 목록
     */
    List<User> findAll();

    /**
     * 사용자 삭제
     * 
     * @param user 삭제할 사용자 엔티티
     */
    void delete(User user);

    /**
     * ID로 사용자 삭제
     * 
     * @param id 삭제할 사용자 ID
     */
    void deleteById(Long id);

    // ========================================
    // 조회 메서드
    // ========================================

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

    /**
     * ID 존재 여부 확인
     * 
     * @param id 확인할 사용자 ID
     * @return 존재하면 true
     */
    boolean existsById(Long id);

    /**
     * 활성 사용자만 조회
     * status가 ACTIVE인 사용자만 반환
     * 
     * @return 활성 사용자 목록
     */
    default List<User> findAllActive() {
        return findByStatus(UserStatus.ACTIVE);
    }
}
