package com.textile.service;

import com.textile.api.dto.ApiDtos.OrderRequest;
import com.textile.domain.CustomerOrder;
import com.textile.exception.OrderNotFoundException;
import com.textile.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final OrderRepository repository;

    @Transactional(readOnly = true)
    public List<CustomerOrder> findAll(String search) {
        return search == null || search.isBlank() ? repository.findAll() :
                repository.findByCustomerNameContainingIgnoreCaseOrderByDueDateAsc(search);
    }
    public CustomerOrder create(OrderRequest request) { return repository.save(apply(new CustomerOrder(), request)); }
    public CustomerOrder update(Long id, OrderRequest request) { return repository.save(apply(get(id), request)); }
    public void delete(Long id) { repository.delete(get(id)); }
    @Transactional(readOnly = true)
    public CustomerOrder get(Long id) { return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id)); }

    private CustomerOrder apply(CustomerOrder order, OrderRequest r) {
        order.setOrderNumber(r.orderNumber());
        order.setCustomerName(r.customerName());
        order.setDueDate(r.dueDate());
        order.setTotalAmount(r.totalAmount());
        order.setStatus(r.status());
        order.setNotes(r.notes());
        return order;
    }
}
