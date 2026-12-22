package br.com.valcir.product_catalog.shared.support.storage.infra.persistence;

import br.com.valcir.product_catalog.shared.support.storage.core.model.File;
import br.com.valcir.product_catalog.shared.infra.persistence.mappers.PersistenceMapper;

public class FileMapper implements PersistenceMapper<File, FileEntity> {

    @Override
    public File toDomain(FileEntity entity) {

        return File.restore(
                entity.getId(),
                entity.getOriginalName(),
                entity.getMimeType(),
                entity.getSize(),
                entity.getKind(),
                entity.getKindId(),
                entity.getFileStatus()
        );
    }

    @Override
    public FileEntity toEntity(File file) {
        FileEntity entity = new FileEntity();

        entity.setId(file.getId());
        entity.setOriginalName(file.getOriginalName());
        entity.setMimeType(file.getMimeType());
        entity.setSize(file.getSize());
        entity.setKind(file.getKind());
        entity.setKindId(file.getKindId());
        entity.setFileStatus(file.getFileStatus());

        return entity;
    }
}
