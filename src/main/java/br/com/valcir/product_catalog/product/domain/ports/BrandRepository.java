package br.com.valcir.product_catalog.product.domain.ports;

import br.com.valcir.product_catalog.product.domain.models.Brand;
import br.com.valcir.product_catalog.shared.domain.ports.BaseRepository;

import java.util.UUID;

public interface BrandRepository extends BaseRepository<Brand, UUID> {
    Boolean exists(UUID brandId);
}
