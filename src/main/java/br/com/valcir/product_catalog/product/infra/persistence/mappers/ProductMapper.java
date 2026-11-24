package br.com.valcir.product_catalog.product.infra.persistence.mappers;

import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;

public class ProductMapper {
    public static Product toDomain(ProductEntity entity) {
        return Product.restore(
                entity.getId(),
                entity.getBrandId(),
                entity.getName(),
                entity.getDescription(),
                entity.isActive()
        );
    }

    public static ProductEntity toEntity(Product product) {
        ProductEntity entity = new ProductEntity();

        entity.setId(product.getId());
        entity.setBrandId(product.getBrandId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setActive(product.getActive());

        return entity;
    }
}
