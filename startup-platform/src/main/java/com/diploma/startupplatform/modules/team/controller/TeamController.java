package com.diploma.startupplatform.modules.team.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.team.dto.*;
import com.diploma.startupplatform.modules.team.service.TeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Tag(name = "Jamoa", description = "Team a'zolarini boshqarish")
@RestController
@RequestMapping("/team")
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @Operation(summary = "Jamoa a'zolarini ko'rish")
    @GetMapping("/startup/{startupId}")
    public ResponseEntity<ApiResponse<List<TeamMemberDto>>> getMembers(@PathVariable UUID startupId) {
        return ResponseEntity.ok(ApiResponse.success(teamService.getTeamMembers(startupId)));
    }

    @Operation(summary = "Jamoa a'zosi qo'shish (to'g'ridan-to'g'ri)")
    @PostMapping("/members")
    public ResponseEntity<ApiResponse<TeamMemberDto>> addMember(@Valid @RequestBody AddTeamMemberRequest request) {
        return ResponseEntity.ok(ApiResponse.success(teamService.addMember(request), "A'zo qo'shildi"));
    }

    @Operation(summary = "Email orqali taklif yuborish")
    @PostMapping("/invitations")
    public ResponseEntity<ApiResponse<Map<String, String>>> invite(@Valid @RequestBody InviteMemberRequest request) {
        String token = teamService.invite(request);
        return ResponseEntity.ok(ApiResponse.success(Map.of("token", token), "Taklif yuborildi"));
    }

    @Operation(summary = "A'zoni jamoadan chiqarish")
    @DeleteMapping("/members/{memberId}")
    public ResponseEntity<ApiResponse<Void>> removeMember(@PathVariable UUID memberId) {
        teamService.removeMember(memberId);
        return ResponseEntity.ok(ApiResponse.success(null, "A'zo jamoadan chiqarildi"));
    }
}
