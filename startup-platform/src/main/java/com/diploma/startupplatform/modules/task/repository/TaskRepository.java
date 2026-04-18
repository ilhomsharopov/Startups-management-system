package com.diploma.startupplatform.modules.task.repository;

import com.diploma.startupplatform.modules.task.entity.Task;
import com.diploma.startupplatform.modules.task.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByStartupIdOrderByPositionOrderAsc(UUID startupId);

    List<Task> findByStartupIdAndStatusOrderByPositionOrderAsc(UUID startupId, TaskStatus status);

    Page<Task> findByAssigneeId(UUID assigneeId, Pageable pageable);

    long countByStartupIdAndStatus(UUID startupId, TaskStatus status);
}
