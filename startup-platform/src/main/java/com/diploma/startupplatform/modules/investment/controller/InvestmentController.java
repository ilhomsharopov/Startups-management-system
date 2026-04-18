package com.diploma.startupplatform.modules.investment.controller;

import com.diploma.startupplatform.common.dto.ApiResponse;
import com.diploma.startupplatform.modules.investment.dto.InvestmentDtos.*;
import com.diploma.startupplatform.modules.investment.service.InvestmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Investitsiya", description = "Funding round va investor takliflari")
@RestController
@RequestMapping("/investments")
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
public class InvestmentController {

    private final InvestmentService investmentService;

    @Operation(summary = "Yangi funding round yaratish")
    @PostMapping("/rounds")
    public ResponseEntity<ApiResponse<FundingRoundDto>> createRound(@Valid @RequestBody CreateFundingRoundRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                investmentService.createRound(request),
                "Funding round yaratildi"
        ));
    }

    @Operation(summary = "Startup fundraising raundlari")
    @GetMapping("/rounds/startup/{startupId}")
    public ResponseEntity<ApiResponse<List<FundingRoundDto>>> getStartupRounds(@PathVariable UUID startupId) {
        return ResponseEntity.ok(ApiResponse.success(investmentService.getStartupRounds(startupId)));
    }

    @Operation(summary = "Investor taklifi yuborish")
    @PreAuthorize("hasRole('INVESTOR')")
    @PostMapping("/offers")
    public ResponseEntity<ApiResponse<OfferDto>> submitOffer(@Valid @RequestBody CreateOfferRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                investmentService.submitOffer(request),
                "Taklif yuborildi"
        ));
    }

    @Operation(summary = "Raundga kelgan takliflar")
    @GetMapping("/rounds/{roundId}/offers")
    public ResponseEntity<ApiResponse<List<OfferDto>>> getRoundOffers(@PathVariable UUID roundId) {
        return ResponseEntity.ok(ApiResponse.success(investmentService.getRoundOffers(roundId)));
    }

    @Operation(summary = "Mening yuborgan takliflarim")
    @GetMapping("/offers/my")
    public ResponseEntity<ApiResponse<List<OfferDto>>> getMyOffers() {
        return ResponseEntity.ok(ApiResponse.success(investmentService.getMyOffers()));
    }

    @Operation(summary = "Taklifga javob berish (accept/reject)")
    @PatchMapping("/offers/{offerId}/respond")
    public ResponseEntity<ApiResponse<OfferDto>> respondToOffer(
            @PathVariable UUID offerId,
            @Valid @RequestBody RespondOfferRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                investmentService.respondToOffer(offerId, request),
                "Javob yuborildi"
        ));
    }
}
