package com.textile.repository;

import com.textile.domain.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findByCustomerNameContainingIgnoreCaseOrderByDueDateAsc(String customerName);
}
