package com.diploma.startupplatform.modules.task.repository;

import com.diploma.startupplatform.modules.task.entity.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MilestoneRepository extends JpaRepository<Milestone, UUID> {
    List<Milestone> findByStartupIdOrderByTargetDateAsc(UUID startupId);
}
