package com.diploma.startupplatform.modules.user.dto;

import com.diploma.startupplatform.modules.user.entity.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class UserDto {
    private UUID id;
    private String email;
    private String username;
    private String firstName;
    private String lastName;
    private String fullName;
    private String phoneNumber;
    private String avatarUrl;
    private String bio;
    private String location;
    private String linkedinUrl;
    private String githubUrl;
    private String websiteUrl;
    private Set<Role> roles;
    private Boolean emailVerified;
    private Boolean verified;
    private String preferredLanguage;
    private LocalDateTime createdAt;
}
