package dev.engripaye.backend.inventory;

import dev.engripaye.backend.business.TenantService;
import dev.engripaye.backend.catalog.ProductDtos;
import dev.engripaye.backend.catalog.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductService productService;
    private final InventoryRepository inventoryRepository;
    private final InventoryAdjustmentRepository inventoryAdjustmentRepository;
    private final TenantService tenantService;

    @Transactional
    public ProductDtos.View adjust(UUID productId, InventoryDtos.Adjust adjust){

    }
}
