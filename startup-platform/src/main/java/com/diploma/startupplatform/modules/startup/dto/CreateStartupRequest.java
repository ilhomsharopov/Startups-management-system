package com.diploma.startupplatform.modules.startup.dto;

import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class CreateStartupRequest {

    @NotBlank(message = "Startup nomi kiritilishi shart")
    @Size(min = 2, max = 150)
    private String name;

    @Size(max = 300)
    private String tagline;

    @Size(max = 5000)
    private String description;

    private Industry industry;

    private StartupStage stage;

    private Visibility visibility;

    @Size(max = 100)
    private String location;

    private Integer foundedYear;

    @Size(max = 255)
    private String websiteUrl;

    private Set<String> tags;

    private Boolean itParkResident;

    @Size(max = 20)
    private String innNumber;
}
