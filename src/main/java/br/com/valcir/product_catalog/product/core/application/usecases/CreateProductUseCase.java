package br.com.valcir.product_catalog.product.core.application.usecases;

import br.com.valcir.product_catalog.product.core.application.dto.commands.CreateProductCommand;
import br.com.valcir.product_catalog.product.core.application.execeptions.BrandNotFoundException;
import br.com.valcir.product_catalog.product.core.application.execeptions.InvalidProductException;
import br.com.valcir.product_catalog.product.core.application.ports.in.CreateProduct;
import br.com.valcir.product_catalog.product.core.application.dto.results.ProductDetailResult;
import br.com.valcir.product_catalog.product.core.domain.exceptions.BrandException;
import br.com.valcir.product_catalog.product.core.domain.exceptions.ProductException;
import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.domain.models.Product;
import br.com.valcir.product_catalog.product.core.application.ports.out.BrandRepository;
import br.com.valcir.product_catalog.product.core.application.ports.out.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CreateProductUseCase implements CreateProduct {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductDetailResult execute(CreateProductCommand data){
        try {
            Optional<Brand> brand = brandRepository.findById(data.brandId());

            if(brand.isEmpty()) {
                throw new BrandNotFoundException(data.brandId());
            }

            Product product = productRepository.save(Product.create(
                    data.brandId(),
                    data.name(),
                    data.description(),
                    true
            ));

            return new ProductDetailResult(product,brand.get());
        } catch (BrandException | ProductException e) {
            throw new InvalidProductException(e.getMessage());
        }
    }
}
