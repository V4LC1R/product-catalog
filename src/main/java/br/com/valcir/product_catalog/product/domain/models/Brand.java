package br.com.valcir.product_catalog.product.domain.models;

import java.util.UUID;

public class Brand {

    private final UUID id;
    private final String name;
    private final Boolean active;

    private Brand(UUID id, String name, Boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    public static Brand create(String name) {
        return new Brand(null, name, true);
    }
}
