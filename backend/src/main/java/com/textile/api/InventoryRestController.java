package com.textile.api;

import com.textile.api.dto.ApiDtos.InventoryRequest;
import com.textile.domain.FabricItem;
import com.textile.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryRestController {
    private final InventoryService service;
    @GetMapping public List<FabricItem> list() { return service.findAll(); }
    @GetMapping("/low-stock") public List<FabricItem> lowStock() { return service.lowStock(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public FabricItem create(@Valid @RequestBody InventoryRequest r) { return service.create(r); }
    @PutMapping("/{id}") @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public FabricItem update(@PathVariable Long id, @Valid @RequestBody InventoryRequest r) { return service.update(id, r); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
