package br.com.valcir.product_catalog.product.core.application.ports.in;

import br.com.valcir.product_catalog.product.core.application.dto.commands.CreateProductCommand;
import br.com.valcir.product_catalog.product.core.application.dto.results.ProductDetailResult;

public interface CreateProduct {
    public ProductDetailResult execute(CreateProductCommand data);
}