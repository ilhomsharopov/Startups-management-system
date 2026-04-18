package com.diploma.startupplatform.modules.team.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.repository.StartupRepository;
import com.diploma.startupplatform.modules.team.dto.*;
import com.diploma.startupplatform.modules.team.entity.TeamInvitation;
import com.diploma.startupplatform.modules.team.entity.TeamMember;
import com.diploma.startupplatform.modules.team.repository.TeamInvitationRepository;
import com.diploma.startupplatform.modules.team.repository.TeamMemberRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.repository.UserRepository;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamMemberRepository teamMemberRepository;
    private final TeamInvitationRepository invitationRepository;
    private final StartupRepository startupRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Transactional
    public TeamMemberDto addMember(AddTeamMemberRequest request) {
        Startup startup = startupRepository.findById(request.getStartupId())
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        // Faqat founder team a'zo qo'sha oladi
        User currentUser = userService.getCurrentUserEntity();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat founder jamoa a'zosi qo'sha oladi");
        }

        if (teamMemberRepository.existsByStartupIdAndUserId(request.getStartupId(), request.getUserId())) {
            throw BusinessException.conflict("Foydalanuvchi allaqachon jamoada");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> BusinessException.notFound("Foydalanuvchi"));

        TeamMember member = TeamMember.builder()
                .startup(startup)
                .user(user)
                .roleInTeam(request.getRoleInTeam())
                .equityPercentage(request.getEquityPercentage())
                .isFounder(false)
                .isActive(true)
                .canManageTasks(request.getCanManageTasks() != null && request.getCanManageTasks())
                .canManageTeam(request.getCanManageTeam() != null && request.getCanManageTeam())
                .canManageFinances(request.getCanManageFinances() != null && request.getCanManageFinances())
                .build();

        TeamMember saved = teamMemberRepository.save(member);
        startup.setTeamSize(startup.getTeamSize() + 1);
        startupRepository.save(startup);

        return toDto(saved);
    }

    @Transactional
    public String invite(InviteMemberRequest request) {
        Startup startup = startupRepository.findById(request.getStartupId())
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        User currentUser = userService.getCurrentUserEntity();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat founder taklif yuborishi mumkin");
        }

        String token = UUID.randomUUID().toString();
        TeamInvitation invitation = TeamInvitation.builder()
                .startup(startup)
                .invitedBy(currentUser)
                .email(request.getEmail().toLowerCase().trim())
                .proposedRole(request.getProposedRole())
                .message(request.getMessage())
                .token(token)
                .status(TeamInvitation.Status.PENDING)
                .build();

        invitationRepository.save(invitation);
        return token;
    }

    @Transactional(readOnly = true)
    public List<TeamMemberDto> getTeamMembers(UUID startupId) {
        return teamMemberRepository.findByStartupId(startupId).stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void removeMember(UUID memberId) {
        TeamMember member = teamMemberRepository.findById(memberId)
                .orElseThrow(() -> BusinessException.notFound("Team member"));

        User currentUser = userService.getCurrentUserEntity();
        if (!member.getStartup().getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Ruxsat yo'q");
        }

        if (member.getIsFounder()) {
            throw BusinessException.badRequest("Founderni jamoadan chiqarib bo'lmaydi");
        }

        member.setDeleted(true);
        teamMemberRepository.save(member);

        Startup startup = member.getStartup();
        startup.setTeamSize(Math.max(1, startup.getTeamSize() - 1));
        startupRepository.save(startup);
    }

    private TeamMemberDto toDto(TeamMember m) {
        return TeamMemberDto.builder()
                .id(m.getId())
                .startupId(m.getStartup().getId())
                .userId(m.getUser().getId())
                .username(m.getUser().getUsername())
                .fullName(m.getUser().getFullName())
                .email(m.getUser().getEmail())
                .avatarUrl(m.getUser().getAvatarUrl())
                .roleInTeam(m.getRoleInTeam())
                .equityPercentage(m.getEquityPercentage())
                .isFounder(m.getIsFounder())
                .isActive(m.getIsActive())
                .canManageTasks(m.getCanManageTasks())
                .canManageTeam(m.getCanManageTeam())
                .canManageFinances(m.getCanManageFinances())
                .joinedAt(m.getCreatedAt())
                .build();
    }
}
