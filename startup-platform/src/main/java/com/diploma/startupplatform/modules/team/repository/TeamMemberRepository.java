package com.diploma.startupplatform.modules.team.repository;

import com.diploma.startupplatform.modules.team.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, UUID> {
    List<TeamMember> findByStartupId(UUID startupId);
    List<TeamMember> findByUserId(UUID userId);
    Optional<TeamMember> findByStartupIdAndUserId(UUID startupId, UUID userId);
    boolean existsByStartupIdAndUserId(UUID startupId, UUID userId);
}
