package com.example.application.user.dto;

import com.example.domain.user.entity.User;
import com.example.domain.user.entity.UserStatus;

import java.time.LocalDateTime;

/**
 * ========================================
 * 사용자 응답 DTO
 * ========================================
 * 
 * API 응답에 사용되는 사용자 정보 DTO입니다.
 * 민감한 정보(비밀번호 등)를 제외한 정보만 포함합니다.
 * 
 * 사용 예시:
 * {@code
 *   User user = userRepository.findById(id).orElseThrow();
 *   UserResponse response = UserResponse.from(user);
 * }
 * 
 * @param id        사용자 ID
 * @param email     사용자 이메일
 * @param name      사용자 이름
 * @param status    사용자 상태
 * @param createdAt 계정 생성 일시
 * @param updatedAt 마지막 수정 일시
 */
public record UserResponse(
        Long id,
        String email,
        String name,
        UserStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    
    /**
     * User 엔티티로부터 UserResponse 생성
     * 
     * 팩토리 메서드 패턴을 사용하여 엔티티와 DTO 간의 변환을 캡슐화합니다.
     * 
     * @param user User 엔티티
     * @return UserResponse DTO
     */
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getName(),
                user.getStatus(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
