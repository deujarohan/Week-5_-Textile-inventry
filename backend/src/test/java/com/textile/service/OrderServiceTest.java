package com.textile.service;

import com.textile.api.dto.ApiDtos.OrderRequest;
import com.textile.domain.CustomerOrder;
import com.textile.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class OrderServiceTest {
    @Test void createsOrder() {
        OrderRepository repository = mock(OrderRepository.class);
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        CustomerOrder order = new OrderService(repository).create(new OrderRequest("ORD-1", "Acme",
                LocalDate.now().plusDays(3), BigDecimal.TEN, CustomerOrder.Status.CONFIRMED, null));
        assertThat(order.getOrderNumber()).isEqualTo("ORD-1");
    }
}
