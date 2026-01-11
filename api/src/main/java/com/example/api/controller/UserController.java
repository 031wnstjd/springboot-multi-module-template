package com.example.api.controller;

import com.example.application.user.dto.CreateUserCommand;
import com.example.application.user.dto.UpdateUserCommand;
import com.example.application.user.dto.UserResponse;
import com.example.application.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ========================================
 * 사용자 REST 컨트롤러
 * ========================================
 * 
 * 사용자 관련 REST API 엔드포인트를 정의합니다.
 * 
 * API 목록:
 * - GET    /api/users          : 전체 사용자 조회
 * - GET    /api/users/{id}     : 사용자 단건 조회
 * - POST   /api/users          : 사용자 생성
 * - PUT    /api/users/{id}     : 사용자 수정
 * - DELETE /api/users/{id}     : 사용자 삭제
 * - PATCH  /api/users/{id}/activate   : 사용자 활성화
 * - PATCH  /api/users/{id}/deactivate : 사용자 비활성화
 * 
 * 응답 형식:
 * - 성공: HTTP 200/201 + JSON 응답
 * - 실패: HTTP 4xx/5xx + 에러 메시지
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    /** 사용자 애플리케이션 서비스 */
    private final UserService userService;

    // ========================================
    // 조회 API
    // ========================================

    /**
     * 전체 사용자 조회
     * 
     * @return 사용자 목록
     * 
     * 예시:
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * 활성 사용자만 조회
     * 
     * @return 활성 사용자 목록
     * 
     * 예시:
     * GET /api/users/active
     */
    @GetMapping("/active")
    public ResponseEntity<List<UserResponse>> getActiveUsers() {
        List<UserResponse> users = userService.getAllActiveUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * 사용자 단건 조회
     * 
     * @param id 사용자 ID
     * @return 사용자 정보
     * 
     * 예시:
     * GET /api/users/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        UserResponse user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    // ========================================
    // 명령 API
    // ========================================

    /**
     * 새 사용자 생성
     * 
     * @param command 사용자 생성 정보
     * @return 생성된 사용자 정보
     * 
     * 예시:
     * POST /api/users
     * Content-Type: application/json
     * {
     *   "email": "test@example.com",
     *   "name": "홍길동",
     *   "password": "password123"
     * }
     */
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserCommand command) {
        UserResponse user = userService.createUser(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    /**
     * 사용자 정보 수정
     * 
     * @param id      사용자 ID
     * @param command 수정할 정보
     * @return 수정된 사용자 정보
     * 
     * 예시:
     * PUT /api/users/1
     * Content-Type: application/json
     * {
     *   "name": "김철수"
     * }
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserCommand command) {
        UserResponse user = userService.updateUser(id, command);
        return ResponseEntity.ok(user);
    }

    /**
     * 사용자 삭제 (Soft Delete)
     * 
     * @param id 삭제할 사용자 ID
     * @return 204 No Content
     * 
     * 예시:
     * DELETE /api/users/1
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 사용자 활성화
     * 
     * @param id 활성화할 사용자 ID
     * @return 활성화된 사용자 정보
     * 
     * 예시:
     * PATCH /api/users/1/activate
     */
    @PatchMapping("/{id}/activate")
    public ResponseEntity<UserResponse> activateUser(@PathVariable Long id) {
        UserResponse user = userService.activateUser(id);
        return ResponseEntity.ok(user);
    }

    /**
     * 사용자 비활성화
     * 
     * @param id 비활성화할 사용자 ID
     * @return 비활성화된 사용자 정보
     * 
     * 예시:
     * PATCH /api/users/1/deactivate
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<UserResponse> deactivateUser(@PathVariable Long id) {
        UserResponse user = userService.deactivateUser(id);
        return ResponseEntity.ok(user);
    }
}
