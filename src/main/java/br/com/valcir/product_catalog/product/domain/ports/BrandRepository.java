package br.com.valcir.product_catalog.product.domain.ports;

import java.util.UUID;

public interface BrandRepository {
    Boolean exists(UUID brandId);
}
