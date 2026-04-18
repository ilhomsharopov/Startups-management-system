package com.diploma.startupplatform.modules.canvas.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

public class CanvasDtos {

    @Data
    public static class UpdateCanvasRequest {
        private String keyPartners;
        private String keyActivities;
        private String keyResources;
        private String valuePropositions;
        private String customerRelationships;
        private String channels;
        private String customerSegments;
        private String costStructure;
        private String revenueStreams;
    }

    @Data
    @Builder
    public static class CanvasDto {
        private UUID id;
        private UUID startupId;
        private String keyPartners;
        private String keyActivities;
        private String keyResources;
        private String valuePropositions;
        private String customerRelationships;
        private String channels;
        private String customerSegments;
        private String costStructure;
        private String revenueStreams;
        private Integer versionNumber;
        private LocalDateTime updatedAt;
    }
}
