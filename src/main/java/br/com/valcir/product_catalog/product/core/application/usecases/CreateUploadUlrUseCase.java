package br.com.valcir.product_catalog.product.core.application.usecases;

import br.com.valcir.product_catalog.shared.support.storage.core.dto.CreateUploadUrlCommand;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.UploadUrlDetailResult;
import br.com.valcir.product_catalog.shared.support.storage.core.port.in.UploadUrl;

import java.util.Date;
import java.util.UUID;

public class CreateUploadUlrUseCase implements UploadUrl {

    @Override
    public UploadUrlDetailResult execute(CreateUploadUrlCommand command){
        UploadUrlDetailResult rr = new UploadUrlDetailResult(
                "",
                new Date(),
                UUID.randomUUID()
        );

        return rr;
    }

}
