package br.com.valcir.product_catalog.shared.support.storage.core.Enuns;

public enum MediaType {
    IMAGE("image", false),
    VIDEO("video", false),
    APPLICATION("application", true);

    private final String description;
    private final boolean available;

    MediaType(String description, boolean available) {
        this.description = description;
        this.available = available;
    }
}
