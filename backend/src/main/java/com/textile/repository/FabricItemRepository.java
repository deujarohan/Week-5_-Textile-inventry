package com.textile.repository;

import com.textile.domain.FabricItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FabricItemRepository extends JpaRepository<FabricItem, Long> {
    @Query("select f from FabricItem f where f.quantityMeters <= f.reorderLevel order by f.quantityMeters")
    List<FabricItem> findLowStock();
}
