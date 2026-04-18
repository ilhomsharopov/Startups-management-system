package com.diploma.startupplatform.modules.task.dto;

import com.diploma.startupplatform.modules.task.enums.TaskPriority;
import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
public class UpdateTaskRequest {

    @Size(max = 200)
    private String title;

    @Size(max = 5000)
    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDateTime dueDate;

    private Integer estimatedHours;

    private Integer actualHours;

    private Integer positionOrder;

    private UUID assigneeId;

    private UUID sprintId;

    private UUID milestoneId;

    private Set<String> tags;
}
