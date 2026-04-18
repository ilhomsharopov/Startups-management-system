package com.diploma.startupplatform.modules.idea.repository;

import com.diploma.startupplatform.modules.idea.entity.Idea;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IdeaRepository extends JpaRepository<Idea, UUID> {

    Page<Idea> findByIndustry(Industry industry, Pageable pageable);

    Page<Idea> findByType(Idea.IdeaType type, Pageable pageable);

    Page<Idea> findByAuthorId(UUID authorId, Pageable pageable);

    @Query("SELECT i FROM Idea i ORDER BY i.likeCount DESC, i.viewCount DESC")
    Page<Idea> findTrending(Pageable pageable);

    @Query("SELECT i FROM Idea i WHERE " +
            "LOWER(i.title) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
            "LOWER(i.description) LIKE LOWER(CONCAT('%', :q, '%'))")
    Page<Idea> search(@Param("q") String query, Pageable pageable);

    @Modifying
    @Query("UPDATE Idea i SET i.viewCount = i.viewCount + 1 WHERE i.id = :id")
    void incrementViewCount(@Param("id") UUID id);

    @Modifying
    @Query("UPDATE Idea i SET i.likeCount = i.likeCount + 1 WHERE i.id = :id")
    void incrementLikeCount(@Param("id") UUID id);
}
