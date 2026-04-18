package com.diploma.startupplatform.modules.team.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.UUID;

@Data
public class InviteMemberRequest {

    @NotNull
    private UUID startupId;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(max = 100)
    private String proposedRole;

    @Size(max = 500)
    private String message;
}
