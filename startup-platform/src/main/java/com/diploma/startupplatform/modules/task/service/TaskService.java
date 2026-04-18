package com.diploma.startupplatform.modules.task.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.repository.StartupRepository;
import com.diploma.startupplatform.modules.task.dto.*;
import com.diploma.startupplatform.modules.task.entity.Task;
import com.diploma.startupplatform.modules.task.enums.TaskPriority;
import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import com.diploma.startupplatform.modules.task.repository.TaskRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.repository.UserRepository;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final StartupRepository startupRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Transactional
    public TaskDto create(CreateTaskRequest request) {
        Startup startup = startupRepository.findById(request.getStartupId())
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        User currentUser = userService.getCurrentUserEntity();

        User assignee = null;
        if (request.getAssigneeId() != null) {
            assignee = userRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> BusinessException.notFound("Assignee"));
        }

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.TODO)
                .priority(request.getPriority() != null ? request.getPriority() : TaskPriority.MEDIUM)
                .dueDate(request.getDueDate())
                .estimatedHours(request.getEstimatedHours())
                .startup(startup)
                .assignee(assignee)
                .reporter(currentUser)
                .tags(request.getTags())
                .positionOrder(0)
                .build();

        return toDto(taskRepository.save(task));
    }

    @Transactional
    public TaskDto update(UUID id, UpdateTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Task"));

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());
        if (request.getEstimatedHours() != null) task.setEstimatedHours(request.getEstimatedHours());
        if (request.getActualHours() != null) task.setActualHours(request.getActualHours());
        if (request.getPositionOrder() != null) task.setPositionOrder(request.getPositionOrder());
        if (request.getTags() != null) task.setTags(request.getTags());

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
            if (request.getStatus() == TaskStatus.DONE && task.getCompletedAt() == null) {
                task.setCompletedAt(LocalDateTime.now());
            }
        }

        if (request.getAssigneeId() != null) {
            User assignee = userRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> BusinessException.notFound("Assignee"));
            task.setAssignee(assignee);
        }

        return toDto(taskRepository.save(task));
    }

    @Transactional
    public TaskDto move(UUID id, MoveTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Task"));
        task.setStatus(request.getNewStatus());
        task.setPositionOrder(request.getNewPosition());
        if (request.getNewStatus() == TaskStatus.DONE && task.getCompletedAt() == null) {
            task.setCompletedAt(LocalDateTime.now());
        }
        return toDto(taskRepository.save(task));
    }

    @Transactional
    public void delete(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Task"));
        task.setDeleted(true);
        taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public TaskDto getById(UUID id) {
        return taskRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> BusinessException.notFound("Task"));
    }

    @Transactional(readOnly = true)
    public KanbanBoardDto getKanbanBoard(UUID startupId) {
        List<Task> allTasks = taskRepository.findByStartupIdOrderByPositionOrderAsc(startupId);

        long total = allTasks.size();
        long todo = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.TODO).count();
        long inProgress = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).count();
        long review = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.REVIEW).count();
        long done = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.DONE).count();
        long blocked = allTasks.stream().filter(t -> t.getStatus() == TaskStatus.BLOCKED).count();

        int completion = total == 0 ? 0 : (int) ((done * 100) / total);

        return KanbanBoardDto.builder()
                .startupId(startupId)
                .todo(allTasks.stream().filter(t -> t.getStatus() == TaskStatus.TODO).map(this::toDto).toList())
                .inProgress(allTasks.stream().filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).map(this::toDto).toList())
                .review(allTasks.stream().filter(t -> t.getStatus() == TaskStatus.REVIEW).map(this::toDto).toList())
                .done(allTasks.stream().filter(t -> t.getStatus() == TaskStatus.DONE).map(this::toDto).toList())
                .blocked(allTasks.stream().filter(t -> t.getStatus() == TaskStatus.BLOCKED).map(this::toDto).toList())
                .stats(KanbanBoardDto.BoardStats.builder()
                        .totalTasks(total)
                        .todoCount(todo)
                        .inProgressCount(inProgress)
                        .reviewCount(review)
                        .doneCount(done)
                        .blockedCount(blocked)
                        .completionPercentage(completion)
                        .build())
                .build();
    }

    private TaskDto toDto(Task t) {
        TaskDto.AssigneeInfo assigneeInfo = null;
        if (t.getAssignee() != null) {
            assigneeInfo = TaskDto.AssigneeInfo.builder()
                    .id(t.getAssignee().getId())
                    .username(t.getAssignee().getUsername())
                    .fullName(t.getAssignee().getFullName())
                    .avatarUrl(t.getAssignee().getAvatarUrl())
                    .build();
        }

        return TaskDto.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .status(t.getStatus())
                .priority(t.getPriority())
                .dueDate(t.getDueDate())
                .completedAt(t.getCompletedAt())
                .estimatedHours(t.getEstimatedHours())
                .actualHours(t.getActualHours())
                .positionOrder(t.getPositionOrder())
                .startupId(t.getStartup().getId())
                .assignee(assigneeInfo)
                .sprintId(t.getSprint() != null ? t.getSprint().getId() : null)
                .milestoneId(t.getMilestone() != null ? t.getMilestone().getId() : null)
                .parentTaskId(t.getParentTask() != null ? t.getParentTask().getId() : null)
                .tags(t.getTags())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}
