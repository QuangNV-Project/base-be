package com.quangnv.service.auth.controller;

import com.quangnv.service.utility_shared.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/health")
public class HealthController {
    @GetMapping("/check")
    public ResponseEntity<ApiResponse<?>> healthcheck() {
        return ResponseEntity.ok(ApiResponse.success("Auth service is ok"));
    }
}

