package br.com.valcir.product_catalog.product.infra.persistence.repositories;

import br.com.valcir.product_catalog.product.infra.persistence.entities.BrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataBrandRepository extends JpaRepository<BrandEntity, UUID> {
}
