package com.diploma.startupplatform.modules.startup.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.startup.dto.CreateStartupRequest;
import com.diploma.startupplatform.modules.startup.dto.StartupDto;
import com.diploma.startupplatform.modules.startup.dto.UpdateStartupRequest;
import com.diploma.startupplatform.modules.startup.enums.Industry;
import com.diploma.startupplatform.modules.startup.enums.StartupStage;
import com.diploma.startupplatform.modules.startup.enums.StartupStatus;
import com.diploma.startupplatform.modules.startup.service.StartupService;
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

@Tag(name = "Startup loyihalari", description = "Startup yaratish, boshqarish, qidirish")
@RestController
@RequestMapping("/startups")
@RequiredArgsConstructor
public class StartupController {

    private final StartupService startupService;

    @Operation(summary = "Ommaviy startup ro'yxati (guest ham ko'ra oladi)")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<StartupDto>>> list(
            @RequestParam(required = false) Industry industry,
            @RequestParam(required = false) StartupStage stage,
            @RequestParam(required = false) StartupStatus status,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(
                startupService.listPublic(industry, stage, status, pageable)
        ));
    }

    @Operation(summary = "Trending startuplar")
    @GetMapping("/trending")
    public ResponseEntity<ApiResponse<Page<StartupDto>>> trending(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(startupService.trending(pageable)));
    }

    @Operation(summary = "Startup qidirish")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<StartupDto>>> search(
            @RequestParam String q,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(startupService.searchPublic(q, pageable)));
    }

    @Operation(summary = "ID bo'yicha startup ma'lumoti")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StartupDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(startupService.getById(id)));
    }

    @Operation(summary = "Slug bo'yicha startup")
    @GetMapping("/slug/{slug}")
    public ResponseEntity<ApiResponse<StartupDto>> getBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.success(startupService.getBySlug(slug)));
    }

    @Operation(summary = "Joriy foydalanuvchining startuplari")
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<Page<StartupDto>>> myStartups(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(startupService.myStartups(pageable)));
    }

    @Operation(summary = "Yangi startup yaratish")
    @PreAuthorize("hasRole('FOUNDER')")
    @PostMapping
    public ResponseEntity<ApiResponse<StartupDto>> create(@Valid @RequestBody CreateStartupRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                startupService.create(request),
                "Startup muvaffaqiyatli yaratildi"
        ));
    }

    @Operation(summary = "Startupni yangilash")
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StartupDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateStartupRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                startupService.update(id, request),
                "Startup yangilandi"
        ));
    }

    @Operation(summary = "Startupni o'chirish (soft delete)")
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        startupService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Startup o'chirildi"));
    }
}
