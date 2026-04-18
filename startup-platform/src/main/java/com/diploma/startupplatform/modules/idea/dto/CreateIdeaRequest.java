package com.diploma.startupplatform.modules.idea.dto;

import com.diploma.startupplatform.modules.idea.entity.Idea;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class CreateIdeaRequest {

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    @Size(max = 5000)
    private String description;

    @Size(max = 2000)
    private String problemStatement;

    @Size(max = 2000)
    private String proposedSolution;

    @Size(max = 500)
    private String targetMarket;

    private Industry industry;

    private Idea.IdeaType type;

    private Boolean isAnonymous;

    @Size(max = 500)
    private String skillsNeeded;

    private Set<String> tags;
}
