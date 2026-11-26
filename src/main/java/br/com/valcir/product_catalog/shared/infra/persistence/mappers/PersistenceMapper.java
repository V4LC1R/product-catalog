package br.com.valcir.product_catalog.shared.infra.persistence.mappers;

public interface PersistenceMapper<D, E> {
    E toEntity(D domain);
    D toDomain(E entity);
}
