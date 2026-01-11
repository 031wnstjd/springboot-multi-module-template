package com.example.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * ========================================
 * 헬스체크 컨트롤러
 * ========================================
 * 
 * 애플리케이션의 상태를 확인하는 엔드포인트를 제공합니다.
 * 로드밸런서, 쿠버네티스 등에서 헬스체크 용도로 사용됩니다.
 * 
 * 엔드포인트:
 * - GET /health : 기본 헬스체크
 * - GET /health/detail : 상세 헬스체크
 * 
 * 참고:
 * - Spring Actuator의 /actuator/health도 사용 가능
 * - 이 컨트롤러는 커스텀 응답이 필요할 때 사용
 */
@RestController
@RequestMapping("/health")
public class HealthController {

    /**
     * 기본 헬스체크
     * 
     * 애플리케이션이 실행 중인지 간단히 확인합니다.
     * 
     * @return "OK" 문자열
     * 
     * 예시:
     * GET /health
     * Response: "OK"
     */
    @GetMapping
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }

    /**
     * 상세 헬스체크
     * 
     * 애플리케이션 상태에 대한 상세 정보를 반환합니다.
     * 
     * @return 상태 정보 맵
     * 
     * 예시:
     * GET /health/detail
     * Response:
     * {
     *   "status": "UP",
     *   "timestamp": "2024-01-15T10:30:00",
     *   "application": "springboot-template",
     *   "version": "0.0.1-SNAPSHOT"
     * }
     */
    @GetMapping("/detail")
    public ResponseEntity<Map<String, Object>> healthDetail() {
        Map<String, Object> healthInfo = new HashMap<>();
        
        healthInfo.put("status", "UP");
        healthInfo.put("timestamp", LocalDateTime.now().toString());
        healthInfo.put("application", "springboot-template");
        healthInfo.put("version", "0.0.1-SNAPSHOT");
        
        return ResponseEntity.ok(healthInfo);
    }
}
