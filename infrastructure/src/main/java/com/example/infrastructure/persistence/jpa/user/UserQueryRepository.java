package com.example.infrastructure.persistence.jpa.user;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.example.domain.user.entity.QUser.user;

/**
 * ========================================
 * 사용자 QueryDSL 리포지토리
 * ========================================
 * 
 * QueryDSL을 사용한 복잡한 동적 쿼리를 담당하는 리포지토리입니다.
 * 타입 안전한 쿼리 작성이 가능하며, 컴파일 시점에 오류를 감지할 수 있습니다.
 * 
 * 사용 시나리오:
 * - 동적 검색 조건이 필요한 경우
 * - 복잡한 조인 쿼리가 필요한 경우
 * - 페이징 및 정렬이 필요한 경우
 * - 통계 쿼리가 필요한 경우
 * 
 * 주의사항:
 * - Q클래스(QUser)는 빌드 시 자동 생성됩니다.
 * - gradle build 실행 후 사용 가능합니다.
 */
@Repository
@RequiredArgsConstructor
@ConditionalOnProperty(name = "persistence.type", havingValue = "jpa", matchIfMissing = true)
public class UserQueryRepository {

    /** QueryDSL 쿼리 팩토리 */
    private final JPAQueryFactory queryFactory;

    // ========================================
    // 동적 검색 메서드
    // ========================================

    /**
     * 동적 조건으로 사용자 검색
     * 
     * 모든 파라미터는 nullable이며, null인 경우 해당 조건은 무시됩니다.
     * 
     * @param email  이메일 검색어 (부분 일치)
     * @param name   이름 검색어 (부분 일치)
     * @param status 사용자 상태
     * @return 조건에 맞는 사용자 목록
     * 
     * 사용 예시:
     * {@code
     *   // 이메일에 "test"가 포함된 활성 사용자 검색
     *   List<User> users = userQueryRepository.searchUsers("test", null, UserStatus.ACTIVE);
     *   
     *   // 모든 조건 적용
     *   List<User> users = userQueryRepository.searchUsers("test", "홍", UserStatus.ACTIVE);
     * }
     */
    public List<User> searchUsers(String email, String name, UserStatus status) {
        return queryFactory
                .selectFrom(user)
                .where(
                        emailContains(email),
                        nameContains(name),
                        statusEquals(status)
                )
                .orderBy(user.createdAt.desc())
                .fetch();
    }

    /**
     * 페이징을 적용한 사용자 검색
     * 
     * @param email  이메일 검색어
     * @param name   이름 검색어
     * @param status 사용자 상태
     * @param offset 시작 위치 (0부터 시작)
     * @param limit  조회 개수
     * @return 조건에 맞는 사용자 목록
     */
    public List<User> searchUsersWithPaging(String email, String name, UserStatus status,
                                            long offset, long limit) {
        return queryFactory
                .selectFrom(user)
                .where(
                        emailContains(email),
                        nameContains(name),
                        statusEquals(status)
                )
                .orderBy(user.createdAt.desc())
                .offset(offset)
                .limit(limit)
                .fetch();
    }

    /**
     * 검색 조건에 맞는 사용자 수 조회
     * 
     * @param email  이메일 검색어
     * @param name   이름 검색어
     * @param status 사용자 상태
     * @return 조건에 맞는 사용자 수
     */
    public long countUsers(String email, String name, UserStatus status) {
        Long count = queryFactory
                .select(user.count())
                .from(user)
                .where(
                        emailContains(email),
                        nameContains(name),
                        statusEquals(status)
                )
                .fetchOne();
        
        return count != null ? count : 0;
    }

    // ========================================
    // 동적 조건 메서드 (BooleanExpression)
    // ========================================
    // 
    // 각 조건 메서드는 null을 반환할 수 있으며,
    // QueryDSL의 where 절에서 null은 자동으로 무시됩니다.
    // ========================================

    /**
     * 이메일 포함 조건
     * 
     * @param email 검색할 이메일
     * @return BooleanExpression 또는 null
     */
    private BooleanExpression emailContains(String email) {
        return email != null ? user.email.containsIgnoreCase(email) : null;
    }

    /**
     * 이름 포함 조건
     * 
     * @param name 검색할 이름
     * @return BooleanExpression 또는 null
     */
    private BooleanExpression nameContains(String name) {
        return name != null ? user.name.containsIgnoreCase(name) : null;
    }

    /**
     * 상태 일치 조건
     * 
     * @param status 사용자 상태
     * @return BooleanExpression 또는 null
     */
    private BooleanExpression statusEquals(UserStatus status) {
        return status != null ? user.status.eq(status) : null;
    }
}
