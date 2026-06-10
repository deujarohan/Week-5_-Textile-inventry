package com.textile.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.textile.api.dto.ApiDtos.CutPlanResponse;
import com.textile.api.dto.ApiDtos.CutRequest;
import com.textile.domain.CutPlan;
import com.textile.repository.CutPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FabricCutOptimizer {
    private final CutPlanRepository repository;
    private final ObjectMapper objectMapper;

    @Transactional
    public CutPlanResponse optimize(CutRequest request) {
        if (request.cuts().stream().anyMatch(cut -> cut.compareTo(request.rollLength()) > 0)) {
            throw new IllegalArgumentException("A cut cannot exceed the roll length");
        }
        List<BigDecimal> sorted = request.cuts().stream().sorted(Comparator.reverseOrder()).toList();
        List<List<BigDecimal>> rolls = new ArrayList<>();
        for (BigDecimal cut : sorted) {
            List<BigDecimal> target = rolls.stream()
                    .filter(roll -> used(roll).add(cut).compareTo(request.rollLength()) <= 0)
                    .findFirst().orElseGet(() -> { List<BigDecimal> roll = new ArrayList<>(); rolls.add(roll); return roll; });
            target.add(cut);
        }
        BigDecimal used = sorted.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal capacity = request.rollLength().multiply(BigDecimal.valueOf(rolls.size()));
        BigDecimal waste = capacity.signum() == 0 ? BigDecimal.ZERO :
                capacity.subtract(used).multiply(BigDecimal.valueOf(100)).divide(capacity, 3, RoundingMode.HALF_UP);
        String planNumber = "CUT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        CutPlan plan = new CutPlan();
        plan.setPlanNumber(planNumber); plan.setRollLength(request.rollLength()); plan.setRollsUsed(rolls.size());
        plan.setWastePercentage(waste);
        try { plan.setAllocationJson(objectMapper.writeValueAsString(rolls)); }
        catch (JsonProcessingException ex) { throw new IllegalStateException("Unable to serialize cut plan", ex); }
        repository.save(plan);
        return new CutPlanResponse(planNumber, request.rollLength(), rolls, used, waste);
    }
    private BigDecimal used(List<BigDecimal> roll) { return roll.stream().reduce(BigDecimal.ZERO, BigDecimal::add); }
}
