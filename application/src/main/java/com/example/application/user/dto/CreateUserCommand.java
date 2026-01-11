package com.example.application.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * ========================================
 * 사용자 생성 커맨드 DTO
 * ========================================
 * 
 * 새로운 사용자를 생성할 때 필요한 데이터를 담는 커맨드 객체입니다.
 * Java Record를 사용하여 불변 객체로 정의합니다.
 * 
 * 사용 예시:
 * {@code
 *   CreateUserCommand command = new CreateUserCommand(
 *       "test@example.com",
 *       "홍길동",
 *       "password123"
 *   );
 *   UserResponse response = userService.createUser(command);
 * }
 * 
 * 유효성 검증:
 * - email: 필수, 이메일 형식
 * - name: 필수, 2~50자
 * - password: 필수, 8~100자
 * 
 * @param email    사용자 이메일 (로그인 ID로 사용)
 * @param name     사용자 이름
 * @param password 비밀번호 (평문, 서비스에서 암호화 처리)
 */
public record CreateUserCommand(
        
        @NotBlank(message = "이메일은 필수입니다.")
        @Email(message = "올바른 이메일 형식이 아닙니다.")
        String email,
        
        @NotBlank(message = "이름은 필수입니다.")
        @Size(min = 2, max = 50, message = "이름은 2~50자 사이여야 합니다.")
        String name,
        
        @NotBlank(message = "비밀번호는 필수입니다.")
        @Size(min = 8, max = 100, message = "비밀번호는 8~100자 사이여야 합니다.")
        String password
) {
}
