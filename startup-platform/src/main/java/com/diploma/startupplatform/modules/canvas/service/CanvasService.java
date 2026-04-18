package com.diploma.startupplatform.modules.canvas.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.canvas.dto.CanvasDtos.*;
import com.diploma.startupplatform.modules.canvas.entity.BusinessCanvas;
import com.diploma.startupplatform.modules.canvas.repository.BusinessCanvasRepository;
import com.diploma.startupplatform.modules.startup.entity.Startup;
import com.diploma.startupplatform.modules.startup.repository.StartupRepository;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CanvasService {

    private final BusinessCanvasRepository canvasRepository;
    private final StartupRepository startupRepository;
    private final UserService userService;

    @Transactional(readOnly = true)
    public CanvasDto getByStartupId(UUID startupId) {
        return canvasRepository.findByStartupId(startupId)
                .map(this::toDto)
                .orElseGet(() -> CanvasDto.builder().startupId(startupId).versionNumber(0).build());
    }

    @Transactional
    public CanvasDto update(UUID startupId, UpdateCanvasRequest request) {
        Startup startup = startupRepository.findById(startupId)
                .orElseThrow(() -> BusinessException.notFound("Startup"));

        User currentUser = userService.getCurrentUserEntity();
        if (!startup.getFounder().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat founder canvas yangilay oladi");
        }

        BusinessCanvas canvas = canvasRepository.findByStartupId(startupId)
                .orElseGet(() -> BusinessCanvas.builder()
                        .startup(startup)
                        .versionNumber(0)
                        .build());

        if (request.getKeyPartners() != null) canvas.setKeyPartners(request.getKeyPartners());
        if (request.getKeyActivities() != null) canvas.setKeyActivities(request.getKeyActivities());
        if (request.getKeyResources() != null) canvas.setKeyResources(request.getKeyResources());
        if (request.getValuePropositions() != null) canvas.setValuePropositions(request.getValuePropositions());
        if (request.getCustomerRelationships() != null) canvas.setCustomerRelationships(request.getCustomerRelationships());
        if (request.getChannels() != null) canvas.setChannels(request.getChannels());
        if (request.getCustomerSegments() != null) canvas.setCustomerSegments(request.getCustomerSegments());
        if (request.getCostStructure() != null) canvas.setCostStructure(request.getCostStructure());
        if (request.getRevenueStreams() != null) canvas.setRevenueStreams(request.getRevenueStreams());

        canvas.setVersionNumber(canvas.getVersionNumber() + 1);
        return toDto(canvasRepository.save(canvas));
    }

    private CanvasDto toDto(BusinessCanvas c) {
        return CanvasDto.builder()
                .id(c.getId())
                .startupId(c.getStartup().getId())
                .keyPartners(c.getKeyPartners())
                .keyActivities(c.getKeyActivities())
                .keyResources(c.getKeyResources())
                .valuePropositions(c.getValuePropositions())
                .customerRelationships(c.getCustomerRelationships())
                .channels(c.getChannels())
                .customerSegments(c.getCustomerSegments())
                .costStructure(c.getCostStructure())
                .revenueStreams(c.getRevenueStreams())
                .versionNumber(c.getVersionNumber())
                .updatedAt(c.getUpdatedAt())
                .build();
    }
}
