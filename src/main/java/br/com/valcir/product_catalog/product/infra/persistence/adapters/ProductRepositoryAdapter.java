package br.com.valcir.product_catalog.product.infra.persistence.adapters;

import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.domain.ports.ProductRepository;
import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import br.com.valcir.product_catalog.product.infra.persistence.mappers.ProductMapper;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {
    private final SpringDataProductRepository repository;

    @Override
    public Product save(Product product){

        ProductEntity entity = ProductMapper.toEntity(product);

        ProductEntity saved = repository.save(entity);

        return ProductMapper.toDomain(saved);
    }
}
