package br.com.valcir.product_catalog.product.infra.persistence.adapters;

import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.domain.ports.ProductRepository;
import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import br.com.valcir.product_catalog.product.infra.persistence.mappers.ProductMapper;
import br.com.valcir.product_catalog.product.infra.persistence.repositories.SpringDataProductRepository;
import br.com.valcir.product_catalog.shared.infra.persistence.adapters.BaseRepositoryAdapter;

import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class ProductRepositoryAdapter
        extends BaseRepositoryAdapter<Product, UUID,ProductEntity>
        implements ProductRepository
{

    public ProductRepositoryAdapter(
            SpringDataProductRepository repository,
            ProductMapper mapper
    ){
        super(repository, mapper);
    }

}
