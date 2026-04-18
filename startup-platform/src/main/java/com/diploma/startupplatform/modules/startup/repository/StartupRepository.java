package com.diploma.startupplatform.modules.startup.repository;

import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StartupRepository extends JpaRepository<Startup, UUID>, JpaSpecificationExecutor<Startup> {

    Optional<Startup> findBySlug(String slug);

    boolean existsBySlug(String slug);

    Page<Startup> findByFounderId(UUID founderId, Pageable pageable);

    Page<Startup> findByVisibility(Visibility visibility, Pageable pageable);

    Page<Startup> findByIndustryAndVisibility(Industry industry, Visibility visibility, Pageable pageable);

    Page<Startup> findByStageAndVisibility(StartupStage stage, Visibility visibility, Pageable pageable);

    Page<Startup> findByStatusAndVisibility(StartupStatus status, Visibility visibility, Pageable pageable);

    @Query("SELECT s FROM Startup s WHERE s.visibility = 'PUBLIC' AND s.featured = true")
    List<Startup> findFeatured();

    @Query("SELECT s FROM Startup s WHERE s.visibility = 'PUBLIC' ORDER BY s.viewCount DESC")
    Page<Startup> findTrending(Pageable pageable);

    @Query("SELECT s FROM Startup s WHERE s.visibility = 'PUBLIC' AND " +
            "(LOWER(s.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(s.tagline) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(s.description) LIKE LOWER(CONCAT('%', :query, '%')))")
    Page<Startup> searchPublic(@Param("query") String query, Pageable pageable);

    @Modifying
    @Query("UPDATE Startup s SET s.viewCount = s.viewCount + 1 WHERE s.id = :id")
    void incrementViewCount(@Param("id") UUID id);
}
