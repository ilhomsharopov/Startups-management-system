package com.diploma.startupplatform.modules.task.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class KanbanBoardDto {
    private UUID startupId;
    private List<TaskDto> todo;
    private List<TaskDto> inProgress;
    private List<TaskDto> review;
    private List<TaskDto> done;
    private List<TaskDto> blocked;
    private BoardStats stats;

    @Data
    @Builder
    public static class BoardStats {
        private Long totalTasks;
        private Long todoCount;
        private Long inProgressCount;
        private Long reviewCount;
        private Long doneCount;
        private Long blockedCount;
        private Integer completionPercentage;
    }
}
