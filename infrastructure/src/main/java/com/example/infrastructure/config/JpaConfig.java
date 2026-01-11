package com.example.infrastructure.config;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * ========================================
 * JPA 설정 클래스
 * ========================================
 * 
 * JPA 및 QueryDSL 관련 설정을 담당합니다.
 * 
 * 활성화 조건:
 * - application.yml에서 persistence.type=jpa 설정 시 활성화
 * - 기본값: jpa (matchIfMissing = true)
 * 
 * 주요 설정:
 * - JPA Auditing 활성화 (생성/수정 일시 자동 기록)
 * - JPA Repository 스캔 경로 설정
 * - QueryDSL JPAQueryFactory 빈 등록
 * 
 * 사용 예시:
 * {@code
 *   # application.yml
 *   persistence:
 *     type: jpa  # JPA 사용
 * }
 */
@Configuration
@ConditionalOnProperty(name = "persistence.type", havingValue = "jpa", matchIfMissing = true)
@EnableJpaAuditing
@EnableJpaRepositories(basePackages = "com.example.infrastructure.persistence.jpa")
public class JpaConfig {

    /**
     * EntityManager 주입
     * JPA 영속성 컨텍스트 관리
     */
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * QueryDSL JPAQueryFactory 빈 등록
     * 
     * QueryDSL을 사용한 타입 안전 쿼리 작성에 사용됩니다.
     * 
     * 사용 예시:
     * {@code
     *   QUser user = QUser.user;
     *   List<User> users = queryFactory
     *       .selectFrom(user)
     *       .where(user.status.eq(UserStatus.ACTIVE))
     *       .fetch();
     * }
     * 
     * @return JPAQueryFactory 인스턴스
     */
    @Bean
    public JPAQueryFactory jpaQueryFactory() {
        return new JPAQueryFactory(entityManager);
    }
}
