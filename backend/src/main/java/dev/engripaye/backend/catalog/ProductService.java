package dev.engripaye.backend.catalog;

import dev.engripaye.backend.business.Business;
import dev.engripaye.backend.business.BusinessRepository;
import dev.engripaye.backend.business.TenantService;
import dev.engripaye.backend.common.ConflictException;
import dev.engripaye.backend.common.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final BusinessRepository businessRepository;
    private final InventoryRepository inventoryRepository;
    private final TenantService tenantService;

    @Transactional
    public ProductDtos create(ProductDtos.Create request) {
        Business business=tenantService.currentBusiness();
        if (productRepository.existsByBusinessAndSku(business, request.sku().trim())) throw new ConflictException("SKU already exists in this business");

        Product product = productRepository.save(new Product(business, request.name().trim(), request.sku().trim(), request.description(), request.unitPrice(), request.reorderLevel()));

        InventoryItem item = inventory.save(new InventoryItem(product));
        return view(product, item);

    }

    @Transactional(readOnly = true)
    public Page<ProductDtos.View> list (String query, Pageable page) {
        Business business = tenantService.currentBusiness();
        return productRepository.findByBusinessAndNameContainingIgnoreCase(business, query == null? "": query.trim(), page).map(this::view);
    }

    @Transactional(readOnly = true)
    public ProductDtos.View get(UUID id){
        return view (product(id));
    }

    @Transactional
    public ProductDtos.View update(UUID id, ProductDtos.Update request) {
        Product product = product(id);
        if(!product.getSku().equals(request.sku().trim())) throw new ConflictException("SKU already exists in this business");
        product.update(request.name().trim(), request.sku().trim(), request.description(), request.unitPrice(), request.reorderLevel(), request.active());
        return view(product);
    }

    public Product product(UUID id){
        return productRepository.findByIdAndBusiness(id, tenantService.currentBusiness())
                .orElseThrow(() -> new RuntimeException("Product not found"));

    }

    private ProductDtos.View view(Product product) {
        return view (product, inventory.findByProduct(product)
                .orElseThrow(() -> new NotFoundException("Inventory item not found")));

    }

    private ProductDtos.View view(Product product, InventoryItem inventoryItem){
        return new ProductDtos.View(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getUnitPrice(),
                product.getReorderLevel(),
                product.isActive(),
                inventoryItem.getQuantity()
        );
    }
}
