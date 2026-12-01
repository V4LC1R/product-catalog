package br.com.valcir.product_catalog.product.application.usecases;

import br.com.valcir.product_catalog.product.application.commands.CreateProductCommand;
import br.com.valcir.product_catalog.product.application.execeptions.BrandNotFoundExeception;
import br.com.valcir.product_catalog.product.application.results.ProductDetailResult;
import br.com.valcir.product_catalog.product.domain.models.Brand;
import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.domain.ports.BrandRepository;
import br.com.valcir.product_catalog.product.domain.ports.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CreateProductUseCase {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductDetailResult execute(CreateProductCommand data){
        Optional<Brand> brand = brandRepository.findById(data.brandId());

        if(brand.isEmpty()) {
            throw new BrandNotFoundExeception(data.brandId());
        }

        Product product = productRepository.save(Product.create(
            data.brandId(),
            data.name(),
            data.description(),
            true
        ));

        return new ProductDetailResult(product,brand.get());
    }
}
