package br.com.valcir.product_catalog.shared.support.storage.core.dto;

public record CreateUploadUrlCommand(
        String mimeType,
        int size,
        String name
) {
}
