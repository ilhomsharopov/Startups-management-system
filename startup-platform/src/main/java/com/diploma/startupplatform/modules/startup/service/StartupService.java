package com.diploma.startupplatform.modules.startup.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.startup.dto.CreateStartupRequest;
import com.diploma.startupplatform.modules.startup.dto.StartupDto;
import com.diploma.startupplatform.modules.startup.dto.UpdateStartupRequest;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.enums.Visibility;
import com.diploma.startupplatform.modules.startup.repository.StartupRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.Locale;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class StartupService {

    private final StartupRepository startupRepository;
    private final UserService userService;

    @Transactional
    public StartupDto create(CreateStartupRequest request) {
        User currentUser = userService.getCurrentUserEntity();

        String slug = generateUniqueSlug(request.getName());

        Startup startup = Startup.builder()
                .name(request.getName())
                .slug(slug)
                .tagline(request.getTagline())
                .description(request.getDescription())
                .industry(request.getIndustry())
                .stage(request.getStage() != null ? request.getStage() : StartupStage.IDEA)
                .status(StartupStatus.IN_PROGRESS)
                .visibility(request.getVisibility() != null ? request.getVisibility() : Visibility.PUBLIC)
                .location(request.getLocation())
                .foundedYear(request.getFoundedYear())
                .websiteUrl(request.getWebsiteUrl())
                .itParkResident(request.getItParkResident() != null && request.getItParkResident())
                .innNumber(request.getInnNumber())
                .founder(currentUser)
                .teamSize(1)
                .tags(request.getTags())
                .build();

        Startup saved = startupRepository.save(startup);
        log.info("New startup created: {} by {}", saved.getName(), currentUser.getUsername());
        return toDto(saved);
    }

    @Transactional
    public StartupDto update(UUID id, UpdateStartupRequest request) {
        Startup startup = startupRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        verifyOwnership(startup);

        if (request.getName() != null) startup.setName(request.getName());
        if (request.getTagline() != null) startup.setTagline(request.getTagline());
        if (request.getDescription() != null) startup.setDescription(request.getDescription());
        if (request.getLogoUrl() != null) startup.setLogoUrl(request.getLogoUrl());
        if (request.getCoverImageUrl() != null) startup.setCoverImageUrl(request.getCoverImageUrl());
        if (request.getWebsiteUrl() != null) startup.setWebsiteUrl(request.getWebsiteUrl());
        if (request.getIndustry() != null) startup.setIndustry(request.getIndustry());
        if (request.getStage() != null) startup.setStage(request.getStage());
        if (request.getStatus() != null) startup.setStatus(request.getStatus());
        if (request.getVisibility() != null) startup.setVisibility(request.getVisibility());
        if (request.getLocation() != null) startup.setLocation(request.getLocation());
        if (request.getFoundedYear() != null) startup.setFoundedYear(request.getFoundedYear());
        if (request.getTeamSize() != null) startup.setTeamSize(request.getTeamSize());
        if (request.getMonthlyRevenue() != null) startup.setMonthlyRevenue(request.getMonthlyRevenue());
        if (request.getMonthlyActiveUsers() != null) startup.setMonthlyActiveUsers(request.getMonthlyActiveUsers());
        if (request.getTags() != null) startup.setTags(request.getTags());
        if (request.getPitchDeckUrl() != null) startup.setPitchDeckUrl(request.getPitchDeckUrl());
        if (request.getItParkResident() != null) startup.setItParkResident(request.getItParkResident());
        if (request.getInnNumber() != null) startup.setInnNumber(request.getInnNumber());

        return toDto(startupRepository.save(startup));
    }

    @Transactional
    public void delete(UUID id) {
        Startup startup = startupRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Startup"));
        verifyOwnership(startup);
        startup.setDeleted(true);
        startupRepository.save(startup);
        log.info("Startup soft-deleted: {}", startup.getName());
    }

    @Transactional
    public StartupDto getById(UUID id) {
        Startup startup = startupRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        // Public ko'rish uchun - view count oshirish
        if (startup.getVisibility() == Visibility.PUBLIC) {
            startupRepository.incrementViewCount(id);
        }
        return toDto(startup);
    }

    @Transactional(readOnly = true)
    public StartupDto getBySlug(String slug) {
        Startup startup = startupRepository.findBySlug(slug)
                .orElseThrow(() -> BusinessException.notFound("Startup"));
        return toDto(startup);
    }

    @Transactional(readOnly = true)
    public Page<StartupDto> listPublic(Industry industry, StartupStage stage, StartupStatus status, Pageable pageable) {
        Page<Startup> page;
        if (industry != null) {
            page = startupRepository.findByIndustryAndVisibility(industry, Visibility.PUBLIC, pageable);
        } else if (stage != null) {
            page = startupRepository.findByStageAndVisibility(stage, Visibility.PUBLIC, pageable);
        } else if (status != null) {
            page = startupRepository.findByStatusAndVisibility(status, Visibility.PUBLIC, pageable);
        } else {
            page = startupRepository.findByVisibility(Visibility.PUBLIC, pageable);
        }
        return page.map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<StartupDto> searchPublic(String query, Pageable pageable) {
        return startupRepository.searchPublic(query, pageable).map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<StartupDto> myStartups(Pageable pageable) {
        User currentUser = userService.getCurrentUserEntity();
        return startupRepository.findByFounderId(currentUser.getId(), pageable).map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<StartupDto> trending(Pageable pageable) {
        return startupRepository.findTrending(pageable).map(this::toDto);
    }

    // ==================== Helper methods ====================

    private void verifyOwnership(Startup startup) {
        User currentUser = userService.getCurrentUserEntity();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Bu startupni o'zgartirish huquqingiz yo'q");
        }
    }

    private String generateUniqueSlug(String name) {
        String baseSlug = toSlug(name);
        String slug = baseSlug;
        int counter = 1;
        while (startupRepository.existsBySlug(slug)) {
            slug = baseSlug + "-" + counter++;
        }
        return slug;
    }

    private String toSlug(String input) {
        String nowhitespace = input.trim().replaceAll("\\s+", "-");
        String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return normalized.toLowerCase(Locale.ENGLISH)
                .replaceAll("[^a-z0-9-]", "")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }

    private StartupDto toDto(Startup s) {
        return StartupDto.builder()
                .id(s.getId())
                .name(s.getName())
                .slug(s.getSlug())
                .tagline(s.getTagline())
                .description(s.getDescription())
                .logoUrl(s.getLogoUrl())
                .coverImageUrl(s.getCoverImageUrl())
                .websiteUrl(s.getWebsiteUrl())
                .industry(s.getIndustry())
                .stage(s.getStage())
                .status(s.getStatus())
                .visibility(s.getVisibility())
                .location(s.getLocation())
                .foundedYear(s.getFoundedYear())
                .teamSize(s.getTeamSize())
                .monthlyRevenue(s.getMonthlyRevenue())
                .monthlyActiveUsers(s.getMonthlyActiveUsers())
                .totalFundingRaised(s.getTotalFundingRaised())
                .viewCount(s.getViewCount())
                .healthScore(s.getHealthScore())
                .progressPercentage(s.getProgressPercentage())
                .itParkResident(s.getItParkResident())
                .innNumber(s.getInnNumber())
                .pitchDeckUrl(s.getPitchDeckUrl())
                .verified(s.getVerified())
                .featured(s.getFeatured())
                .tags(s.getTags())
                .founder(StartupDto.FounderInfo.builder()
                        .id(s.getFounder().getId())
                        .username(s.getFounder().getUsername())
                        .fullName(s.getFounder().getFullName())
                        .avatarUrl(s.getFounder().getAvatarUrl())
                        .build())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
}
