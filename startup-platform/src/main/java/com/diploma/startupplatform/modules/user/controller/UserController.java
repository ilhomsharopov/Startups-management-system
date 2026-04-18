package com.diploma.startupplatform.modules.user.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.user.dto.UpdateUserRequest;
import com.diploma.startupplatform.modules.user.dto.UserDto;
import com.diploma.startupplatform.modules.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Foydalanuvchilar", description = "Profil boshqaruvi")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Joriy foydalanuvchi profilini olish")
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserDto>> getCurrentUser() {
        return ResponseEntity.ok(ApiResponse.success(userService.getCurrentUser()));
    }

    @Operation(summary = "ID bo'yicha foydalanuvchi ma'lumotini olish")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUserById(id)));
    }

    @Operation(summary = "Profil ma'lumotlarini yangilash")
    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserDto>> updateProfile(@Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                userService.updateProfile(request),
                "Profil muvaffaqiyatli yangilandi"
        ));
    }
}
