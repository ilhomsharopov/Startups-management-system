package com.diploma.startupplatform.modules.idea.dto;

import com.diploma.startupplatform.modules.idea.entity.Idea;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class IdeaDto {
    private UUID id;
    private String title;
    private String description;
    private String problemStatement;
    private String proposedSolution;
    private String targetMarket;
    private Industry industry;
    private Idea.IdeaType type;
    private Idea.IdeaStatus status;
    private Boolean isAnonymous;
    private Long likeCount;
    private Long viewCount;
    private Long bookmarkCount;
    private String skillsNeeded;
    private Set<String> tags;
    private AuthorInfo author;
    private LocalDateTime createdAt;

    @Data
    @Builder
    public static class AuthorInfo {
        private UUID id;
        private String username;
        private String fullName;
        private String avatarUrl;
    }
}
