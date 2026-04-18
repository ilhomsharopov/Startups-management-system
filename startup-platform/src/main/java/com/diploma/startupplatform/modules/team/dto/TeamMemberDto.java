package com.diploma.startupplatform.modules.team.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TeamMemberDto {
    private UUID id;
    private UUID startupId;
    private UUID userId;
    private String username;
    private String fullName;
    private String email;
    private String avatarUrl;
    private String roleInTeam;
    private BigDecimal equityPercentage;
    private Boolean isFounder;
    private Boolean isActive;
    private Boolean canManageTasks;
    private Boolean canManageTeam;
    private Boolean canManageFinances;
    private LocalDateTime joinedAt;
}
