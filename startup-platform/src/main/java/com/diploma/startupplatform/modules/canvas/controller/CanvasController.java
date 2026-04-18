package com.diploma.startupplatform.modules.canvas.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.canvas.dto.CanvasDtos.*;
import com.diploma.startupplatform.modules.canvas.service.CanvasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Business Model Canvas")
@RestController
@RequestMapping("/canvases")
@RequiredArgsConstructor
public class CanvasController {

    private final CanvasService canvasService;

    @Operation(summary = "Startup uchun canvas")
    @GetMapping("/startup/{startupId}")
    public ResponseEntity<ApiResponse<CanvasDto>> getByStartup(@PathVariable UUID startupId) {
        return ResponseEntity.ok(ApiResponse.success(canvasService.getByStartupId(startupId)));
    }

    @Operation(summary = "Canvas yangilash")
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/startup/{startupId}")
    public ResponseEntity<ApiResponse<CanvasDto>> update(
            @PathVariable UUID startupId,
            @Valid @RequestBody UpdateCanvasRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                canvasService.update(startupId, request),
                "Canvas yangilandi"
        ));
    }
}
