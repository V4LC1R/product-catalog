package br.com.valcir.product_catalog.product.presentation.controllers;

import br.com.valcir.product_catalog.product.core.application.dto.commands.CreateProductCommand;
import br.com.valcir.product_catalog.product.core.application.ports.in.CreateProduct;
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
    private final CreateProduct createProduct;

    @PostMapping
    public ResponseEntity<ProductResource> crete(@RequestBody @Valid CreateProductCommand dto){
        var product = createProduct.execute(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProductResource.from(product));
    }

    @PostMapping("/upload-image-authorize")
    public ResponseEntity<ProductResource> getAuthorizedUrlToUpload(@RequestBody @Valid CreateProductCommand dto){
        var product = createProduct.execute(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProductResource.from(product));
    }
}
