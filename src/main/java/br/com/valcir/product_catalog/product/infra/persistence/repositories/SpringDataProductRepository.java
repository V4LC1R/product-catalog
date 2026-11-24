package br.com.valcir.product_catalog.product.infra.persistence.repositories;

import br.com.valcir.product_catalog.product.infra.persistence.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataProductRepository extends JpaRepository<ProductEntity, UUID> {
}
