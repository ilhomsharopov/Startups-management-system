package com.diploma.startupplatform.modules.task.repository;

import com.diploma.startupplatform.modules.task.entity.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, UUID> {
    List<Sprint> findByStartupIdOrderByStartDateDesc(UUID startupId);
    Optional<Sprint> findByStartupIdAndIsActiveTrue(UUID startupId);
}
