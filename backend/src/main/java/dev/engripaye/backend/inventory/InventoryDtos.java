package dev.engripaye.backend.inventory;

import jakarta.validation.constraints.*;

public final class InventoryDtos {
    private InventoryDtos() {}
    public record Adjust(@NotNull @Min(-1000000) @Max(1000000)
    Integer delta, @NotBlank @Size(max = 300)
                        String reason){


    }
}
