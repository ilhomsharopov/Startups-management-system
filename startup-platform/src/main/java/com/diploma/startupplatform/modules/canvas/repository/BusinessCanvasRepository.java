package com.diploma.startupplatform.modules.canvas.repository;

import com.diploma.startupplatform.modules.canvas.entity.BusinessCanvas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BusinessCanvasRepository extends JpaRepository<BusinessCanvas, UUID> {
    Optional<BusinessCanvas> findByStartupId(UUID startupId);
}
