package com.textile.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.textile.api.dto.ApiDtos.CutRequest;
import com.textile.repository.CutPlanRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class FabricCutOptimizerTest {
    @Test void appliesFirstFitDecreasing() {
        var optimizer = new FabricCutOptimizer(mock(CutPlanRepository.class), new ObjectMapper());
        var result = optimizer.optimize(new CutRequest(new BigDecimal("10"), List.of(
                new BigDecimal("6"), new BigDecimal("4"), new BigDecimal("4"), new BigDecimal("2"))));
        assertThat(result.rolls()).hasSize(2);
        assertThat(result.usedLength()).isEqualByComparingTo("16");
        assertThat(result.wastePercentage()).isEqualByComparingTo("20");
    }
}
