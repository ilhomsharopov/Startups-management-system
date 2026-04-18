package com.diploma.startupplatform.modules.idea.entity;

import com.diploma.startupplatform.common.entity.BaseEntity;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

import java.util.HashSet;
import java.util.Set;

/**
 * G'oyalar bozori - founder g'oyalarini post qiladi, boshqalar ko'radi,
 * qiziqqan bo'lsa bog'lanadi yoki o'z startupi uchun ilhom oladi.
 */
@Entity
@Table(name = "ideas", indexes = {
        @Index(name = "idx_idea_author", columnList = "author_id"),
        @Index(name = "idx_idea_industry", columnList = "industry")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLRestriction("deleted = false")
public class Idea extends BaseEntity {

    public enum IdeaType {
        PUBLIC,              // Oddiy g'oya
        LOOKING_FOR_COFOUNDER,  // Co-founder qidirayapti
        LOOKING_FOR_IDEA     // Men odamman, g'oya qidirayapman
    }

    public enum IdeaStatus {
        OPEN,
        CLAIMED,    // Kimdir olib ishlay boshladi
        ARCHIVED
    }

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "problem_statement", columnDefinition = "TEXT")
    private String problemStatement;

    @Column(name = "proposed_solution", columnDefinition = "TEXT")
    private String proposedSolution;

    @Column(name = "target_market", length = 500)
    private String targetMarket;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Industry industry;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private IdeaType type = IdeaType.PUBLIC;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private IdeaStatus status = IdeaStatus.OPEN;

    @Column(name = "is_anonymous", nullable = false)
    @Builder.Default
    private Boolean isAnonymous = false;

    @Column(name = "like_count")
    @Builder.Default
    private Long likeCount = 0L;

    @Column(name = "view_count")
    @Builder.Default
    private Long viewCount = 0L;

    @Column(name = "bookmark_count")
    @Builder.Default
    private Long bookmarkCount = 0L;

    @Column(name = "skills_needed", length = 500)
    private String skillsNeeded; // Agar co-founder qidirayotgan bo'lsa

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @ElementCollection
    @CollectionTable(name = "idea_tags", joinColumns = @JoinColumn(name = "idea_id"))
    @Column(name = "tag", length = 50)
    @Builder.Default
    private Set<String> tags = new HashSet<>();
}
