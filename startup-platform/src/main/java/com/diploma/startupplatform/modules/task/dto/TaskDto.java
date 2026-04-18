package com.diploma.startupplatform.modules.task.dto;

import com.diploma.startupplatform.modules.task.enums.TaskPriority;
import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
public class TaskDto {
    private UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime dueDate;
    private LocalDateTime completedAt;
    private Integer estimatedHours;
    private Integer actualHours;
    private Integer positionOrder;
    private UUID startupId;
    private AssigneeInfo assignee;
    private UUID sprintId;
    private UUID milestoneId;
    private UUID parentTaskId;
    private Set<String> tags;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    public static class AssigneeInfo {
        private UUID id;
        private String username;
        private String fullName;
        private String avatarUrl;
    }
}
