package br.com.valcir.product_catalog.shared.core.application.ports;

import java.util.List;
import java.util.Optional;

public interface  BaseRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean existsById(ID id);
    void deleteById(ID id);
}