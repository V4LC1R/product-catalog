package br.com.valcir.product_catalog.product.application.execeptions;

import br.com.valcir.product_catalog.product.domain.exceptions.BrandException;

import java.util.UUID;

public class BrandNotFoundExeception extends BrandException {
    public BrandNotFoundExeception(UUID brandId) {
        super("Brand not found ");
    }
}
