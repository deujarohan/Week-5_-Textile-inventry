package com.textile.api;

import com.textile.api.dto.ApiDtos.OrderRequest;
import com.textile.domain.CustomerOrder;
import com.textile.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderRestController {
    private final OrderService service;
    @GetMapping public List<CustomerOrder> list(@RequestParam(required = false) String search) { return service.findAll(search); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public CustomerOrder create(@Valid @RequestBody OrderRequest r) { return service.create(r); }
    @PutMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public CustomerOrder update(@PathVariable Long id, @Valid @RequestBody OrderRequest r) { return service.update(id, r); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
