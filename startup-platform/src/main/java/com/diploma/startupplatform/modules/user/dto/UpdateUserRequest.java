package com.diploma.startupplatform.modules.user.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    @Size(max = 20)
    private String phoneNumber;

    @Size(max = 2000)
    private String bio;

    @Size(max = 100)
    private String location;

    @Size(max = 255)
    private String linkedinUrl;

    @Size(max = 255)
    private String githubUrl;

    @Size(max = 255)
    private String websiteUrl;

    @Size(max = 500)
    private String avatarUrl;

    @Size(max = 5)
    private String preferredLanguage;
}
