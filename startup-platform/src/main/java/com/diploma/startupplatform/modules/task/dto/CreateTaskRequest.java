package com.diploma.startupplatform.modules.task.dto;

import com.diploma.startupplatform.modules.task.enums.TaskPriority;
import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
public class CreateTaskRequest {

    @NotBlank(message = "Task nomi kiritilishi shart")
    @Size(max = 200)
    private String title;

    @Size(max = 5000)
    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDateTime dueDate;

    private Integer estimatedHours;

    @NotNull(message = "Startup ID kerak")
    private UUID startupId;

    private UUID assigneeId;

    private UUID sprintId;

    private UUID milestoneId;

    private UUID parentTaskId;

    private Set<String> tags;
}
