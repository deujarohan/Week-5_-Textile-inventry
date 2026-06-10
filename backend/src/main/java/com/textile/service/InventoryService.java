package com.textile.service;

import com.textile.api.dto.ApiDtos.InventoryRequest;
import com.textile.domain.FabricItem;
import com.textile.exception.InventoryNotFoundException;
import com.textile.repository.FabricItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryService {
    private final FabricItemRepository repository;
    @Transactional(readOnly = true) public List<FabricItem> findAll() { return repository.findAll(); }
    @Transactional(readOnly = true) public List<FabricItem> lowStock() { return repository.findLowStock(); }
    public FabricItem create(InventoryRequest r) { return repository.save(apply(new FabricItem(), r)); }
    public FabricItem update(Long id, InventoryRequest r) { return repository.save(apply(get(id), r)); }
    public void delete(Long id) { repository.delete(get(id)); }
    @Transactional(readOnly = true) public FabricItem get(Long id) {
        return repository.findById(id).orElseThrow(() -> new InventoryNotFoundException(id));
    }
    private FabricItem apply(FabricItem item, InventoryRequest r) {
        item.setSku(r.sku()); item.setName(r.name()); item.setColor(r.color()); item.setMaterial(r.material());
        item.setQuantityMeters(r.quantityMeters()); item.setReorderLevel(r.reorderLevel()); item.setUnitCost(r.unitCost());
        return item;
    }
}
