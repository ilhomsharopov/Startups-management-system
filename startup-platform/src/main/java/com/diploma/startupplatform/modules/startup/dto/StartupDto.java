package com.diploma.startupplatform.modules.startup.dto;

import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class StartupDto {
    private UUID id;
    private String name;
    private String slug;
    private String tagline;
    private String description;
    private String logoUrl;
    private String coverImageUrl;
    private String websiteUrl;
    private Industry industry;
    private StartupStage stage;
    private StartupStatus status;
    private Visibility visibility;
    private String location;
    private Integer foundedYear;
    private Integer teamSize;
    private BigDecimal monthlyRevenue;
    private Integer monthlyActiveUsers;
    private BigDecimal totalFundingRaised;
    private Long viewCount;
    private Integer healthScore;
    private Integer progressPercentage;
    private Boolean itParkResident;
    private String innNumber;
    private String pitchDeckUrl;
    private Boolean verified;
    private Boolean featured;
    private Set<String> tags;
    private FounderInfo founder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    public static class FounderInfo {
        private UUID id;
        private String username;
        private String fullName;
        private String avatarUrl;
    }
}
