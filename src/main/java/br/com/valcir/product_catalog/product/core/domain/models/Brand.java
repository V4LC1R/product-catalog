package br.com.valcir.product_catalog.product.core.domain.models;

import br.com.valcir.product_catalog.product.core.domain.exceptions.BrandException;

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

    public static Brand restore(UUID id, String name, Boolean active ){

        if (name == null || name.isBlank()) {
            throw new BrandException("Product name is required");
        }

        return new Brand(id,  name,active);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }
}
