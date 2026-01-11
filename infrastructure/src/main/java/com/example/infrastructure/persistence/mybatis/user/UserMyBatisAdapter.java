package com.example.infrastructure.persistence.mybatis.user;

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
 * 사용자 리포지토리 어댑터 (MyBatis 구현)
 * ========================================
 * 
 * 도메인 계층의 UserRepository 인터페이스를 MyBatis로 구현한 어댑터입니다.
 * 
 * 어댑터 패턴 적용:
 * - 도메인 인터페이스(UserRepository)와 기술 구현(UserMapper) 연결
 * - 도메인 계층은 MyBatis에 대해 알지 못함 (DIP 원칙)
 * - 기술 교체 시 이 어댑터만 수정하면 됨
 * 
 * 활성화 조건:
 * - persistence.type=mybatis 설정 시 활성화
 * 
 * @see UserRepository
 * @see UserMapper
 */
@Repository
@RequiredArgsConstructor
@ConditionalOnProperty(name = "persistence.type", havingValue = "mybatis")
public class UserMyBatisAdapter implements UserRepository {

    /** MyBatis 매퍼 */
    private final UserMapper userMapper;

    // ========================================
    // 기본 CRUD 메서드 구현
    // ========================================

    /**
     * {@inheritDoc}
     * 
     * MyBatis에서는 insert 후 ID가 자동으로 엔티티에 설정됩니다.
     * (useGeneratedKeys="true" keyProperty="id" 설정 필요)
     */
    @Override
    public User save(User user) {
        if (user.getId() == null) {
            userMapper.insert(user);
        } else {
            userMapper.update(user);
        }
        return user;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(userMapper.findById(id));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(userMapper.findByEmail(email));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(User user) {
        if (user.getId() != null) {
            userMapper.deleteById(user.getId());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteById(Long id) {
        userMapper.deleteById(id);
    }

    // ========================================
    // 조회 메서드 구현
    // ========================================

    /**
     * {@inheritDoc}
     */
    @Override
    public List<User> findByStatus(UserStatus status) {
        return userMapper.findByStatus(status);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByEmail(String email) {
        return userMapper.countByEmail(email) > 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsById(Long id) {
        return userMapper.countById(id) > 0;
    }
}
