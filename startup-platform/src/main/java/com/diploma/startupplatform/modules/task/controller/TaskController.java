package com.diploma.startupplatform.modules.task.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.task.dto.*;
import com.diploma.startupplatform.modules.task.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Tasks", description = "Task va Kanban board boshqaruvi")
@RestController
@RequestMapping("/tasks")
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @Operation(summary = "Task yaratish")
    @PostMapping
    public ResponseEntity<ApiResponse<TaskDto>> create(@Valid @RequestBody CreateTaskRequest request) {
        return ResponseEntity.ok(ApiResponse.success(taskService.create(request), "Task yaratildi"));
    }

    @Operation(summary = "Task ma'lumotini olish")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(taskService.getById(id)));
    }

    @Operation(summary = "Kanban board")
    @GetMapping("/board/{startupId}")
    public ResponseEntity<ApiResponse<KanbanBoardDto>> getBoard(@PathVariable UUID startupId) {
        return ResponseEntity.ok(ApiResponse.success(taskService.getKanbanBoard(startupId)));
    }

    @Operation(summary = "Task yangilash")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateTaskRequest request) {
        return ResponseEntity.ok(ApiResponse.success(taskService.update(id, request), "Task yangilandi"));
    }

    @Operation(summary = "Taskni drag-and-drop bilan ko'chirish")
    @PatchMapping("/{id}/move")
    public ResponseEntity<ApiResponse<TaskDto>> move(
            @PathVariable UUID id,
            @Valid @RequestBody MoveTaskRequest request) {
        return ResponseEntity.ok(ApiResponse.success(taskService.move(id, request)));
    }

    @Operation(summary = "Task o'chirish")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        taskService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Task o'chirildi"));
    }
}
