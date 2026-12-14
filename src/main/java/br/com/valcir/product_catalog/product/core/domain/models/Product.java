package br.com.valcir.product_catalog.product.core.domain.models;

import br.com.valcir.product_catalog.product.core.domain.exceptions.ProductException;

import java.util.UUID;

public class Product {
    private  final UUID id;
    private  final UUID brandId;
    private final String name;
    private  final String description;
    private  final Boolean active;

    private Product(UUID id,UUID brandId,String name,String description, Boolean active){
        this.id = id;
        this.brandId = brandId;
        this.name = name;
        this.description = description;
        this.active = active;
    }

    public static Product create(UUID brandId, String name, String description, Boolean active ){

        if (brandId == null) {
            throw new ProductException("Brand is required");
        }

        if (name == null || name.isBlank()) {
            throw new ProductException("Product name is required");
        }

        return  new Product(null,brandId,  name, description,active);
    };

    public static Product restore(UUID id,UUID brandId, String name, String description, Boolean active ){
        if (brandId == null) {
            throw new ProductException("Brand is required");
        }

        if (name == null || name.isBlank()) {
            throw new ProductException("Product name is required");
        }

        return new Product(id,brandId,  name, description,active);
    }

    public UUID getId() {
        return id;
    }

    public UUID getBrandId() {
        return brandId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getActive() {
        return active;
    }
}
