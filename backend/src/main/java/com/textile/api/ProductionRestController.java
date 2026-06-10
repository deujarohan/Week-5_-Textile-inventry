package com.textile.api;

import com.textile.api.dto.ApiDtos.JobRequest;
import com.textile.domain.ProductionJob;
import com.textile.service.ProductionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/production")
@RequiredArgsConstructor
public class ProductionRestController {
    private final ProductionService service;
    @GetMapping public List<ProductionJob> list() { return service.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ProductionJob create(@Valid @RequestBody JobRequest request) { return service.create(request); }
    @PatchMapping("/{id}/status") public ProductionJob status(@PathVariable Long id, @RequestParam ProductionJob.Status status) {
        return service.updateStatus(id, status);
    }
    @PostMapping("/schedule/spt") @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public List<ProductionJob> spt() { return service.scheduleSpt(); }
    @PostMapping("/schedule/edd") @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public List<ProductionJob> edd() { return service.scheduleEdd(); }
}
