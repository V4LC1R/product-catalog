package br.com.valcir.product_catalog.shared.support.storage.infra.persistence;

import br.com.valcir.product_catalog.shared.infra.persistence.adapters.BaseRepositoryAdapter;
import br.com.valcir.product_catalog.shared.support.storage.core.model.File;
import br.com.valcir.product_catalog.shared.support.storage.core.port.out.FileRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class FileRepositoryAdapter
        extends BaseRepositoryAdapter<File, UUID, FileEntity>
        implements FileRepository
{
    public FileRepositoryAdapter(
            SpringDataFileRepository fileRepository,
            FileMapper fileMapper
    ){
        super(fileRepository,fileMapper);
    }
}
