package br.com.valcir.product_catalog.product.infra.persistence.adapters;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.application.ports.out.BrandRepository;
import br.com.valcir.product_catalog.product.infra.persistence.entities.BrandEntity;
import br.com.valcir.product_catalog.product.infra.persistence.mappers.BrandMapper;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataBrandRepository;
import br.com.valcir.product_catalog.shared.infra.persistence.adapters.BaseRepositoryAdapter;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class BrandRepositoryAdapter
        extends BaseRepositoryAdapter<Brand, UUID, BrandEntity>
        implements BrandRepository
{
    public BrandRepositoryAdapter(
            SpringDataBrandRepository brandRepository,
            BrandMapper brandMapper
    ){
        super(brandRepository,brandMapper);
    }
}
