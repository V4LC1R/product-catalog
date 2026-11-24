package br.com.valcir.product_catalog.product.domain.ports;

import br.com.valcir.product_catalog.product.domain.models.Product;

public interface ProductRepository {
    Product save(Product product);
}
