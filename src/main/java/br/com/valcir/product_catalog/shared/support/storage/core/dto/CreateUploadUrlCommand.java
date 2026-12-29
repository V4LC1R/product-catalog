package br.com.valcir.product_catalog.shared.support.storage.core.dto;

import br.com.valcir.product_catalog.shared.support.storage.core.Enuns.MediaType;

public record CreateUploadUrlCommand(
        MediaType mediaType,
        String originalName,
        String mimeType,
        long size
) {
}
