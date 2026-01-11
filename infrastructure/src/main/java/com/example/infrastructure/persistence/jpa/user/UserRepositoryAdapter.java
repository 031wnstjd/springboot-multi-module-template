package com.example.infrastructure.persistence.jpa.user;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;
import com.example.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * ========================================
 * 사용자 리포지토리 어댑터 (JPA 구현)
 * ========================================
 * 
 * 도메인 계층의 UserRepository 인터페이스를 JPA로 구현한 어댑터입니다.
 * 
 * 어댑터 패턴 적용:
 * - 도메인 인터페이스(UserRepository)와 기술 구현(UserJpaRepository) 연결
 * - 도메인 계층은 JPA에 대해 알지 못함 (DIP 원칙)
 * - 기술 교체 시 이 어댑터만 수정하면 됨
 * 
 * 활성화 조건:
 * - persistence.type=jpa 설정 시 활성화 (기본값)
 * 
 * @see UserRepository
 * @see UserJpaRepository
 */
@Repository
@RequiredArgsConstructor
@ConditionalOnProperty(name = "persistence.type", havingValue = "jpa", matchIfMissing = true)
public class UserRepositoryAdapter implements UserRepository {

    /** Spring Data JPA 리포지토리 */
    private final UserJpaRepository userJpaRepository;

    // ========================================
    // 기본 CRUD 메서드 구현
    // ========================================

    /**
     * {@inheritDoc}
     */
    @Override
    public User save(User user) {
        return userJpaRepository.save(user);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(User user) {
        userJpaRepository.delete(user);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }

    // ========================================
    // 조회 메서드 구현
    // ========================================

    /**
     * {@inheritDoc}
     */
    @Override
    public List<User> findByStatus(UserStatus status) {
        return userJpaRepository.findByStatus(status);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsById(Long id) {
        return userJpaRepository.existsById(id);
    }
}
