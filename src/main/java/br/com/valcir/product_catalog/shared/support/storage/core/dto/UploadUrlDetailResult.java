package br.com.valcir.product_catalog.shared.support.storage.core.dto;

import java.util.Date;
import java.util.UUID;

public record UploadUrlDetailResult(
    String url,
    Date expires,
    UUID id
) {
}
