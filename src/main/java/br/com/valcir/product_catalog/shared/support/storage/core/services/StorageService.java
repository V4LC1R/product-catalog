package br.com.valcir.product_catalog.shared.support.storage.core.services;

import br.com.valcir.product_catalog.shared.support.storage.core.dto.CreateUploadUrlCommand;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.UploadUrlDetailResult;
import br.com.valcir.product_catalog.shared.support.storage.core.model.File;
import br.com.valcir.product_catalog.shared.support.storage.core.port.out.FileRepository;
import br.com.valcir.product_catalog.shared.support.storage.core.port.out.StorageProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class StorageService {

    private final FileRepository fileRepository;
    private final StorageProvider storageProvider;

    public UploadUrlDetailResult createTemp(CreateUploadUrlCommand command,String context){
        File fileTemp =  File.create(
                command.originalName(),
                command.mimeType(),
                command.size(),
                context,
                null
        );

        File file = fileRepository.save(fileTemp);

        Date duration = Date.from(
                Instant.now().plus(storageProvider.getTTL())
        );

        String url = storageProvider.generateUrlUpload(kind,file.getId().toString());

        return new UploadUrlDetailResult(url,duration,file);
    }
}
