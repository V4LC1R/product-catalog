package br.com.valcir.product_catalog.product.core.application.dto.commands;

import java.util.UUID;

public record CreateProductCommand(
        UUID brandId,
        String name,
        String description
) {
}
