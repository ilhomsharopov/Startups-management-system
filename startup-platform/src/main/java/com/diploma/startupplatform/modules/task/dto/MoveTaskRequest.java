package com.diploma.startupplatform.modules.task.dto;

import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MoveTaskRequest {

    @NotNull
    private TaskStatus newStatus;

    @NotNull
    private Integer newPosition;
}
