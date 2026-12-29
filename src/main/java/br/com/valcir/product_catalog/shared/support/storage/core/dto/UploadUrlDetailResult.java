package br.com.valcir.product_catalog.shared.support.storage.core.dto;

import br.com.valcir.product_catalog.shared.support.storage.core.model.File;

import java.util.Date;
import java.util.UUID;

public record UploadUrlDetailResult(
    String url,
    Date expires,
    File file
) {
}
