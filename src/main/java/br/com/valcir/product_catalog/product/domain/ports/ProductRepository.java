package br.com.valcir.product_catalog.product.domain.ports;

import br.com.valcir.product_catalog.product.domain.models.Brand;
import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.shared.domain.ports.BaseRepository;

import java.util.UUID;

public interface ProductRepository extends BaseRepository<Product, UUID> {
    Product save(Product product);
}
