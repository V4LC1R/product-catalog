package br.com.valcir.product_catalog.product.infra.persistence.mappers;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.infra.persistence.entities.BrandEntity;
import br.com.valcir.product_catalog.shared.infra.persistence.mappers.PersistenceMapper;
import org.springframework.stereotype.Component;

@Component
public class BrandMapper implements PersistenceMapper<Brand, BrandEntity> {
    @Override
    public Brand toDomain(BrandEntity entity) {

        return Brand.restore(
                entity.getId(),
                entity.getName(),
                entity.isActive()
        );
    }

    @Override
    public BrandEntity toEntity(Brand brand) {
        BrandEntity entity = new BrandEntity();

        entity.setId(brand.getId());
        entity.setName(brand.getName());
        entity.setActive(brand.getActive());

        return entity;
    }
}