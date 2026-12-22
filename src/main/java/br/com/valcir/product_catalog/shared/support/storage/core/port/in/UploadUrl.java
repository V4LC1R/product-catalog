package br.com.valcir.product_catalog.shared.support.storage.core.port.in;

import br.com.valcir.product_catalog.shared.support.storage.core.dto.CreateUploadUrlCommand;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.UploadUrlDetailResult;

public interface UploadUrl {
    public UploadUrlDetailResult execute(CreateUploadUrlCommand command);
}
