package com.diploma.startupplatform.modules.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Email yoki username kiritilishi shart")
    private String identifier;

    @NotBlank(message = "Parol kiritilishi shart")
    private String password;
}
