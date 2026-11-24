package br.com.valcir.product_catalog.product.application.dtos;

import java.util.UUID;

public record CreateProductDTO(
        UUID brandId,
        String name,
        String description
) {
}
