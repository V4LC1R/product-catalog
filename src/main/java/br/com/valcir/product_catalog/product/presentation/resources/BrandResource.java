package br.com.valcir.product_catalog.product.presentation.resources;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;

import java.util.UUID;

public record BrandResource(
        UUID id,
        String name
) {
    public static BrandResource from(Brand brand) {
        return new BrandResource(
                brand.getId(),
                brand.getName()
        );
    }
}
