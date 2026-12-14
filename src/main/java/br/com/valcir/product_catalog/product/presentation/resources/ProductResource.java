package br.com.valcir.product_catalog.product.presentation.resources;

import br.com.valcir.product_catalog.product.core.application.dto.results.ProductDetailResult;
import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.domain.models.Product;

import java.util.UUID;

public record ProductResource(
        UUID id,
        String name,
        String description,
        boolean active,
        BrandResource brand
) {
    public static ProductResource from(ProductDetailResult result) {
        Product product = result.product();
        Brand brand = result.brand();

        return new ProductResource(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getActive(),
                BrandResource.from(brand)
        );
    }
}
