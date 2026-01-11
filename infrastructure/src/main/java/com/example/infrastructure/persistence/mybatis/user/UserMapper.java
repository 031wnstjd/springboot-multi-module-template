package com.example.infrastructure.persistence.mybatis.user;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

/**
 * ========================================
 * 사용자 MyBatis 매퍼 인터페이스
 * ========================================
 * 
 * MyBatis를 사용한 사용자 데이터 접근 매퍼입니다.
 * SQL은 별도의 XML 파일(UserMapper.xml)에서 정의합니다.
 * 
 * 매퍼 파일 위치:
 * - resources/mapper/user/UserMapper.xml
 * 
 * 주의사항:
 * - @Mapper 어노테이션으로 MyBatis 스캔 대상 지정
 * - 메서드 파라미터에 @Param 어노테이션 필수
 * - 이 매퍼는 직접 사용하지 않고, UserMyBatisAdapter를 통해 사용
 * 
 * @see UserMyBatisAdapter
 */
@Mapper
public interface UserMapper {

    // ========================================
    // 조회 메서드
    // ========================================

    /**
     * ID로 사용자 조회
     * 
     * @param id 사용자 ID
     * @return 사용자 정보 (없으면 null)
     */
    User findById(@Param("id") Long id);

    /**
     * 이메일로 사용자 조회
     * 
     * @param email 사용자 이메일
     * @return 사용자 정보 (없으면 null)
     */
    User findByEmail(@Param("email") String email);

    /**
     * 모든 사용자 조회
     * 
     * @return 전체 사용자 목록
     */
    List<User> findAll();

    /**
     * 상태별 사용자 조회
     * 
     * @param status 사용자 상태
     * @return 해당 상태의 사용자 목록
     */
    List<User> findByStatus(@Param("status") UserStatus status);

    /**
     * 이메일 존재 여부 확인
     * 
     * @param email 확인할 이메일
     * @return 존재하면 1, 없으면 0
     */
    int countByEmail(@Param("email") String email);

    /**
     * ID 존재 여부 확인
     * 
     * @param id 확인할 ID
     * @return 존재하면 1, 없으면 0
     */
    int countById(@Param("id") Long id);

    // ========================================
    // 명령 메서드
    // ========================================

    /**
     * 사용자 등록
     * 
     * @param user 등록할 사용자 정보
     * @return 영향받은 행 수
     */
    int insert(User user);

    /**
     * 사용자 정보 수정
     * 
     * @param user 수정할 사용자 정보
     * @return 영향받은 행 수
     */
    int update(User user);

    /**
     * 사용자 삭제 (물리적 삭제)
     * 
     * @param id 삭제할 사용자 ID
     * @return 영향받은 행 수
     */
    int deleteById(@Param("id") Long id);
}
