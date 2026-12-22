package br.com.valcir.product_catalog.shared.support.storage.infra.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public abstract class SpringDataFileRepository implements JpaRepository<FileEntity, UUID> {
}
