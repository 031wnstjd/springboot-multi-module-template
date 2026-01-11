package com.example.application.user.service;

import com.example.application.user.dto.CreateUserCommand;
import com.example.application.user.dto.UpdateUserCommand;
import com.example.application.user.dto.UserResponse;
import com.example.domain.user.entity.User;
import com.example.domain.user.repository.UserRepository;
import com.example.support.exception.BusinessException;
import com.example.support.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * ========================================
 * 사용자 애플리케이션 서비스
 * ========================================
 * 
 * 사용자 관련 유스케이스를 구현하는 애플리케이션 서비스입니다.
 * 도메인 로직을 조합하여 비즈니스 유스케이스를 완성합니다.
 * 
 * 책임:
 * - 트랜잭션 경계 설정
 * - 도메인 객체 조합 및 오케스트레이션
 * - DTO ↔ 도메인 엔티티 변환
 * - 비즈니스 규칙 검증 (도메인 규칙은 엔티티에서)
 * 
 * 주의사항:
 * - 이 서비스는 비밀번호 암호화를 하지 않습니다.
 * - 실제 사용 시 PasswordEncoder를 주입받아 사용해야 합니다.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    /** 사용자 리포지토리 */
    private final UserRepository userRepository;

    // ========================================
    // 조회 유스케이스
    // ========================================

    /**
     * 사용자 단건 조회
     * 
     * @param id 조회할 사용자 ID
     * @return 사용자 응답 DTO
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    public UserResponse getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        return UserResponse.from(user);
    }

    /**
     * 이메일로 사용자 조회
     * 
     * @param email 조회할 이메일
     * @return 사용자 응답 DTO
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        return UserResponse.from(user);
    }

    /**
     * 모든 활성 사용자 조회
     * 
     * @return 활성 사용자 목록
     */
    public List<UserResponse> getAllActiveUsers() {
        return userRepository.findAllActive().stream()
                .map(UserResponse::from)
                .toList();
    }

    /**
     * 모든 사용자 조회
     * 
     * @return 전체 사용자 목록
     */
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
    }

    // ========================================
    // 명령 유스케이스
    // ========================================

    /**
     * 새 사용자 생성
     * 
     * @param command 사용자 생성 커맨드
     * @return 생성된 사용자 응답 DTO
     * @throws BusinessException 이메일이 이미 사용 중인 경우
     */
    @Transactional
    public UserResponse createUser(CreateUserCommand command) {
        // 이메일 중복 검증
        if (userRepository.existsByEmail(command.email())) {
            throw new BusinessException(ErrorCode.USER_EMAIL_DUPLICATED);
        }
        
        // 사용자 엔티티 생성
        // 주의: 실제 프로젝트에서는 password를 암호화해야 합니다.
        User user = User.builder()
                .email(command.email())
                .name(command.name())
                .password(command.password()) // TODO: 암호화 필요
                .build();
        
        // 저장 및 반환
        User savedUser = userRepository.save(user);
        return UserResponse.from(savedUser);
    }

    /**
     * 사용자 정보 수정
     * 
     * @param id      수정할 사용자 ID
     * @param command 수정 커맨드
     * @return 수정된 사용자 응답 DTO
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserCommand command) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        // 도메인 메서드를 통한 수정
        user.updateName(command.name());
        
        // JPA Dirty Checking에 의해 자동 저장됨
        return UserResponse.from(user);
    }

    /**
     * 사용자 삭제 (Soft Delete)
     * 
     * @param id 삭제할 사용자 ID
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        // Soft Delete 수행
        user.delete();
    }

    /**
     * 사용자 활성화
     * 
     * @param id 활성화할 사용자 ID
     * @return 활성화된 사용자 응답 DTO
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    @Transactional
    public UserResponse activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        user.activate();
        return UserResponse.from(user);
    }

    /**
     * 사용자 비활성화
     * 
     * @param id 비활성화할 사용자 ID
     * @return 비활성화된 사용자 응답 DTO
     * @throws BusinessException 사용자를 찾을 수 없는 경우
     */
    @Transactional
    public UserResponse deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        
        user.deactivate();
        return UserResponse.from(user);
    }
}
