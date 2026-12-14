package br.com.valcir.product_catalog.product.core.application.ports.out;

import br.com.valcir.product_catalog.product.core.domain.models.Product;
import br.com.valcir.product_catalog.shared.core.application.ports.BaseRepository;

import java.util.UUID;

public interface ProductRepository extends BaseRepository<Product, UUID> {
    Product save(Product product);
}
