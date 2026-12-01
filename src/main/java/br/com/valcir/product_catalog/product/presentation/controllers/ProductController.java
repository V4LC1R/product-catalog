package br.com.valcir.product_catalog.product.presentation.controllers;

import br.com.valcir.product_catalog.product.application.commands.CreateProductCommand;
import br.com.valcir.product_catalog.product.application.usecases.CreateProductUseCase;
import br.com.valcir.product_catalog.product.presentation.resources.ProductResource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class ProductController {
    private final CreateProductUseCase createProductUseCase;

    @PostMapping
    public ResponseEntity<ProductResource> crete(@RequestBody @Valid CreateProductCommand dto){
        var product = createProductUseCase.execute(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProductResource.from(product));
    }
}
