package com.diploma.startupplatform.modules.team.repository;

import com.diploma.startupplatform.modules.team.entity.TeamInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeamInvitationRepository extends JpaRepository<TeamInvitation, UUID> {
    Optional<TeamInvitation> findByToken(String token);
    List<TeamInvitation> findByStartupId(UUID startupId);
    List<TeamInvitation> findByEmail(String email);
}
