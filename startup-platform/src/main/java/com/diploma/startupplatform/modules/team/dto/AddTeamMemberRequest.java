package com.diploma.startupplatform.modules.team.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class AddTeamMemberRequest {

    @NotNull
    private UUID startupId;

    @NotNull
    private UUID userId;

    @NotBlank
    @Size(max = 100)
    private String roleInTeam;

    @DecimalMin("0.00")
    @DecimalMax("100.00")
    private BigDecimal equityPercentage;

    private Boolean canManageTasks;
    private Boolean canManageTeam;
    private Boolean canManageFinances;
}
