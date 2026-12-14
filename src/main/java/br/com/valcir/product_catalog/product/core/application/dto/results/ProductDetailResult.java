package br.com.valcir.product_catalog.product.core.application.dto.results;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.domain.models.Product;

public record ProductDetailResult(
        Product product,
        Brand brand
) {
}
