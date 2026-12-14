package dev.engripaye.backend.inventory;

import dev.engripaye.backend.catalog.Product;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Table(name = "inventory_items")
@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class InventoryItem {

    @Id
    private UUID id =  UUID.randomUUID();
    @Version
    private Long version;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;
    @Column(nullable = false)
    private int quantity;
    @Column(nullable = false)
    private Instant updatedAt = Instant.now();
    private InventoryItem(Product product){
        this.product = product;
    }
    public void adjust(int delta){
        quantity += delta;
        updatedAt = Instant.now();
    }
}
