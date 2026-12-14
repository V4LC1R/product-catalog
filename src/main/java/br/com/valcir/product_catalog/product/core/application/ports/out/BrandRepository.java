package br.com.valcir.product_catalog.product.core.application.ports.out;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.shared.core.application.ports.BaseRepository;

import java.util.UUID;

public interface BrandRepository extends BaseRepository<Brand, UUID> {

}
