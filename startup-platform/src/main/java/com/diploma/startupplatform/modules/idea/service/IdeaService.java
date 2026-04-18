package com.diploma.startupplatform.modules.idea.service;

import com.diploma.startupplatform.common.exception.BusinessException;
import com.diploma.startupplatform.modules.idea.dto.CreateIdeaRequest;
import com.diploma.startupplatform.modules.idea.dto.IdeaDto;
import com.diploma.startupplatform.modules.idea.entity.Idea;
import com.diploma.startupplatform.modules.idea.repository.IdeaRepository;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.user.entity.User;
import com.diploma.startupplatform.modules.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IdeaService {

    private final IdeaRepository ideaRepository;
    private final UserService userService;

    @Transactional
    public IdeaDto create(CreateIdeaRequest request) {
        User author = userService.getCurrentUserEntity();

        Idea idea = Idea.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .problemStatement(request.getProblemStatement())
                .proposedSolution(request.getProposedSolution())
                .targetMarket(request.getTargetMarket())
                .industry(request.getIndustry())
                .type(request.getType() != null ? request.getType() : Idea.IdeaType.PUBLIC)
                .status(Idea.IdeaStatus.OPEN)
                .isAnonymous(request.getIsAnonymous() != null && request.getIsAnonymous())
                .skillsNeeded(request.getSkillsNeeded())
                .tags(request.getTags())
                .author(author)
                .build();

        return toDto(ideaRepository.save(idea));
    }

    @Transactional
    public IdeaDto getById(UUID id) {
        Idea idea = ideaRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Idea"));
        ideaRepository.incrementViewCount(id);
        return toDto(idea);
    }

    @Transactional(readOnly = true)
    public Page<IdeaDto> list(Industry industry, Idea.IdeaType type, Pageable pageable) {
        Page<Idea> page;
        if (industry != null) {
            page = ideaRepository.findByIndustry(industry, pageable);
        } else if (type != null) {
            page = ideaRepository.findByType(type, pageable);
        } else {
            page = ideaRepository.findAll(pageable);
        }
        return page.map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<IdeaDto> trending(Pageable pageable) {
        return ideaRepository.findTrending(pageable).map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<IdeaDto> search(String query, Pageable pageable) {
        return ideaRepository.search(query, pageable).map(this::toDto);
    }

    @Transactional
    public void like(UUID id) {
        if (!ideaRepository.existsById(id)) {
            throw BusinessException.notFound("Idea");
        }
        ideaRepository.incrementLikeCount(id);
    }

    @Transactional
    public IdeaDto claim(UUID id) {
        Idea idea = ideaRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Idea"));

        if (idea.getStatus() == Idea.IdeaStatus.CLAIMED) {
            throw BusinessException.conflict("Bu g'oya allaqachon olib ishlanmoqda");
        }
        idea.setStatus(Idea.IdeaStatus.CLAIMED);
        return toDto(ideaRepository.save(idea));
    }

    @Transactional
    public void delete(UUID id) {
        Idea idea = ideaRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("Idea"));

        User currentUser = userService.getCurrentUserEntity();
        if (!idea.getAuthor().getId().equals(currentUser.getId())) {
            throw BusinessException.forbidden("Faqat muallif o'chira oladi");
        }

        idea.setDeleted(true);
        ideaRepository.save(idea);
    }

    private IdeaDto toDto(Idea i) {
        IdeaDto.AuthorInfo authorInfo = null;
        if (!Boolean.TRUE.equals(i.getIsAnonymous()) && i.getAuthor() != null) {
            authorInfo = IdeaDto.AuthorInfo.builder()
                    .id(i.getAuthor().getId())
                    .username(i.getAuthor().getUsername())
                    .fullName(i.getAuthor().getFullName())
                    .avatarUrl(i.getAuthor().getAvatarUrl())
                    .build();
        }

        return IdeaDto.builder()
                .id(i.getId())
                .title(i.getTitle())
                .description(i.getDescription())
                .problemStatement(i.getProblemStatement())
                .proposedSolution(i.getProposedSolution())
                .targetMarket(i.getTargetMarket())
                .industry(i.getIndustry())
                .type(i.getType())
                .status(i.getStatus())
                .isAnonymous(i.getIsAnonymous())
                .likeCount(i.getLikeCount())
                .viewCount(i.getViewCount())
                .bookmarkCount(i.getBookmarkCount())
                .skillsNeeded(i.getSkillsNeeded())
                .tags(i.getTags())
                .author(authorInfo)
                .createdAt(i.getCreatedAt())
                .build();
    }
}
