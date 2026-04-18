package com.diploma.startupplatform.modules.idea.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.idea.dto.CreateIdeaRequest;
import com.diploma.startupplatform.modules.idea.dto.IdeaDto;
import com.diploma.startupplatform.modules.idea.entity.Idea;
import com.diploma.startupplatform.modules.idea.service.IdeaService;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "G'oyalar bozori", description = "Startup g'oyalari va co-founder qidiruvi")
@RestController
@RequestMapping("/ideas")
@RequiredArgsConstructor
public class IdeaController {

    private final IdeaService ideaService;

    @Operation(summary = "G'oyalar ro'yxati (public)")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<IdeaDto>>> list(
            @RequestParam(required = false) Industry industry,
            @RequestParam(required = false) Idea.IdeaType type,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.list(industry, type, pageable)));
    }

    @Operation(summary = "Trending g'oyalar")
    @GetMapping("/trending")
    public ResponseEntity<ApiResponse<Page<IdeaDto>>> trending(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.trending(pageable)));
    }

    @Operation(summary = "G'oya qidirish")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<IdeaDto>>> search(
            @RequestParam String q,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.search(q, pageable)));
    }

    @Operation(summary = "G'oya tafsiloti")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IdeaDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.getById(id)));
    }

    @Operation(summary = "Yangi g'oya yaratish")
    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<ApiResponse<IdeaDto>> create(@Valid @RequestBody CreateIdeaRequest request) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.create(request), "G'oya e'lon qilindi"));
    }

    @Operation(summary = "G'oyaga layk qo'yish")
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/{id}/like")
    public ResponseEntity<ApiResponse<Void>> like(@PathVariable UUID id) {
        ideaService.like(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Layk qo'yildi"));
    }

    @Operation(summary = "G'oyani olib ishlashni boshlash (claim)")
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/{id}/claim")
    public ResponseEntity<ApiResponse<IdeaDto>> claim(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(ideaService.claim(id), "G'oya olindi"));
    }

    @Operation(summary = "G'oyani o'chirish")
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        ideaService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "G'oya o'chirildi"));
    }
}
