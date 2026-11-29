package dev.engripaye.backend.inventory;

import dev.engripaye.backend.catalog.Product;
import dev.engripaye.backend.identity.AppUser;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "inventory_adjustments")
public class InventoryAdjustment {

    @Id
    private UUID id =  UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performed_by", nullable = false)
    private AppUser performedBy;

    @Column(nullable = false)
    private int delta;

    @Column(nullable = false)
    private String reason;

    @Column(name = "quantity_after", nullable = false)
    private int quantityAfter;

    @Column(nullable = false, updatable = false)
    private Instant createdAt =  Instant.now();


    public InventoryAdjustment(Product product, int delta, String reason, int quantityAfter) {
        this.product = product;
        this.delta = delta;
        this.reason = reason;
        this.quantityAfter = quantityAfter;
    }
}
