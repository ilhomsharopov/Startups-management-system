package com.diploma.startupplatform.modules.investment.repository;

import com.diploma.startupplatform.modules.investment.entity.FundingRound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FundingRoundRepository extends JpaRepository<FundingRound, UUID> {
    List<FundingRound> findByStartupIdOrderByCreatedAtDesc(UUID startupId);
    List<FundingRound> findByStatus(FundingRound.RoundStatus status);
}
