package br.com.valcir.product_catalog.product.core.application.usecases;

import br.com.valcir.product_catalog.product.core.application.validations.ProductMediaValidation;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.CreateUploadUrlCommand;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.UploadUrlDetailResult;
import br.com.valcir.product_catalog.shared.support.storage.core.port.in.UploadUrl;
import br.com.valcir.product_catalog.shared.support.storage.core.services.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CreateUploadUlrUseCase implements UploadUrl {

    private final ProductMediaValidation mediaValidation;
    private final StorageService storageService;

    @Override
    public UploadUrlDetailResult execute(CreateUploadUrlCommand command){

        mediaValidation.validate(command);

        return storageService.createTemp(command,"product");
    }

}
