package br.com.valcir.product_catalog.product.infra.persistence.adapters;

import br.com.valcir.product_catalog.product.core.domain.models.Product;
import br.com.valcir.product_catalog.product.core.application.ports.out.ProductRepository;
import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import br.com.valcir.product_catalog.product.infra.persistence.mappers.ProductMapper;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataBrandRepository;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataProductRepository;
import br.com.valcir.product_catalog.shared.infra.persistence.adapters.BaseRepositoryAdapter;

import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class ProductRepositoryAdapter
        extends BaseRepositoryAdapter<Product, UUID, ProductEntity>
        implements ProductRepository {

    private final SpringDataBrandRepository brandRepository;

    public ProductRepositoryAdapter(
            SpringDataProductRepository repository,
            ProductMapper mapper,
            SpringDataBrandRepository brandRepository
    ) {
        super(repository, mapper);
        this.brandRepository = brandRepository;
    }

    @Override
    public Product save(Product domain) {
        ProductEntity entity = mapper.toEntity(domain);

        entity.setBrand(
                brandRepository.getReferenceById(domain.getBrandId())
        );

        ProductEntity saved = repository.save(entity);

        return mapper.toDomain(saved);
    }
}