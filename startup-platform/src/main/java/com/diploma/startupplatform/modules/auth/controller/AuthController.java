package com.diploma.startupplatform.modules.auth.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.auth.dto.AuthResponse;
import com.diploma.startupplatform.modules.auth.dto.LoginRequest;
import com.diploma.startupplatform.modules.auth.dto.RefreshTokenRequest;
import com.diploma.startupplatform.modules.auth.dto.RegisterRequest;
import com.diploma.startupplatform.modules.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Autentifikatsiya", description = "Ro'yxatdan o'tish, kirish, token yangilash")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Yangi foydalanuvchini ro'yxatdan o'tkazish")
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Ro'yxatdan o'tish muvaffaqiyatli yakunlandi"));
    }

    @Operation(summary = "Tizimga kirish")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Kirish muvaffaqiyatli"));
    }

    @Operation(summary = "Access tokenni refresh token orqali yangilash")
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        AuthResponse response = authService.refreshToken(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
