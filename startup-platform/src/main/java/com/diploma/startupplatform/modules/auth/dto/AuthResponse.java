package com.diploma.startupplatform.modules.auth.dto;

import com.diploma.startupplatform.modules.user.entity.Role;
import lombok.Builder;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long expiresIn;
    private UserInfo user;

    @Data
    @Builder
    public static class UserInfo {
        private UUID id;
        private String email;
        private String username;
        private String fullName;
        private String avatarUrl;
        private Set<Role> roles;
        private Boolean emailVerified;
        private Boolean verified;
    }
}
