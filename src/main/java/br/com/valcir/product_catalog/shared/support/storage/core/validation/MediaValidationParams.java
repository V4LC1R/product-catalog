package br.com.valcir.product_catalog.shared.support.storage.core.validation;

public record MediaValidationParams(
        long maxSize,
        int maxQtd
) {
}
