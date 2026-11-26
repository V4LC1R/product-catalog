package br.com.valcir.product_catalog.product.application.results;

import br.com.valcir.product_catalog.product.domain.models.Brand;
import br.com.valcir.product_catalog.product.domain.models.Product;

public record ProductDetailResult(
        Product product,
        Brand brand
) {
}
