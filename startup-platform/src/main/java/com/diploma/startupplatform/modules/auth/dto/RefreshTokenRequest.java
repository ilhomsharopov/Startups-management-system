package com.diploma.startupplatform.modules.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RefreshTokenRequest {

    @NotBlank(message = "Refresh token kiritilishi shart")
    private String refreshToken;
}
