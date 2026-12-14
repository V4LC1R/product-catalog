package br.com.valcir.product_catalog.shared.infra.persistence.adapters;

import br.com.valcir.product_catalog.shared.core.application.ports.BaseRepository;
import br.com.valcir.product_catalog.shared.infra.persistence.mappers.PersistenceMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public abstract class BaseRepositoryAdapter<T, ID, E>
        implements BaseRepository<T, ID> {

    protected final JpaRepository<E, ID> repository;
    protected final PersistenceMapper<T, E> mapper;

    protected BaseRepositoryAdapter(
            JpaRepository<E, ID> repository,
            PersistenceMapper<T, E> mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public T save(T domain) {
        E entity = mapper.toEntity(domain);
        E saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<T> findById(ID id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsById(ID id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(ID id) {
        repository.deleteById(id);
    }
}