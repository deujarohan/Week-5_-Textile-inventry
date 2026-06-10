package com.textile.service;

import com.textile.api.dto.ApiDtos.InventoryRequest;
import com.textile.repository.FabricItemRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class InventoryServiceTest {
    @Test void createsInventoryItem() {
        FabricItemRepository repository = mock(FabricItemRepository.class);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        var item = new InventoryService(repository).create(new InventoryRequest("FAB-1", "Cotton",
                "White", "Cotton", BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ONE));
        assertThat(item.getSku()).isEqualTo("FAB-1");
    }
}
