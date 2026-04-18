package com.diploma.startupplatform.modules.startup.dto;

import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Set;

@Data
public class UpdateStartupRequest {

    @Size(min = 2, max = 150)
    private String name;

    @Size(max = 300)
    private String tagline;

    @Size(max = 5000)
    private String description;

    @Size(max = 500)
    private String logoUrl;

    @Size(max = 500)
    private String coverImageUrl;

    @Size(max = 255)
    private String websiteUrl;

    private Industry industry;

    private StartupStage stage;

    private StartupStatus status;

    private Visibility visibility;

    @Size(max = 100)
    private String location;

    private Integer foundedYear;

    private Integer teamSize;

    private BigDecimal monthlyRevenue;

    private Integer monthlyActiveUsers;

    private Set<String> tags;

    @Size(max = 500)
    private String pitchDeckUrl;

    private Boolean itParkResident;

    @Size(max = 20)
    private String innNumber;
}
