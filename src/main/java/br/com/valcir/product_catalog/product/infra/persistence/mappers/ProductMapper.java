package br.com.valcir.product_catalog.product.infra.persistence.mappers;

import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.infra.persistence.entities.BrandEntity;
import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import br.com.valcir.product_catalog.shared.infra.persistence.mappers.PersistenceMapper;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements PersistenceMapper<Product, ProductEntity> {
    @Override
    public  Product toDomain(ProductEntity entity) {

        return Product.restore(
                entity.getId(),
                entity.getBrand().getId(),
                entity.getName(),
                entity.getDescription(),
                entity.isActive()
        );
    }

    @Override
    public ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();

        entity.setId(product.getId());

        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setActive(product.getActive());

        return entity;
    }
}
