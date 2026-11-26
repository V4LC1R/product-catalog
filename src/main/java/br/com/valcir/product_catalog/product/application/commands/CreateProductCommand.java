package br.com.valcir.product_catalog.product.application.commands;

import java.util.UUID;

public record CreateProductCommand(
        UUID brandId,
        String name,
        String description
) {
}
