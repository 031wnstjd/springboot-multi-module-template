package com.example.application.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * ========================================
 * 사용자 정보 수정 커맨드 DTO
 * ========================================
 * 
 * 기존 사용자 정보를 수정할 때 사용하는 커맨드 객체입니다.
 * 
 * 사용 예시:
 * {@code
 *   UpdateUserCommand command = new UpdateUserCommand("김철수");
 *   UserResponse response = userService.updateUser(userId, command);
 * }
 * 
 * @param name 변경할 사용자 이름
 */
public record UpdateUserCommand(
        
        @NotBlank(message = "이름은 필수입니다.")
        @Size(min = 2, max = 50, message = "이름은 2~50자 사이여야 합니다.")
        String name
) {
}
