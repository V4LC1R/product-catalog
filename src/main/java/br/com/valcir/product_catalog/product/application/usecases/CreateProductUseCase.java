package br.com.valcir.product_catalog.product.application.usecases;

import br.com.valcir.product_catalog.product.application.dtos.CreateProductDTO;
import br.com.valcir.product_catalog.product.application.execeptions.BrandNotFoundExeception;
import br.com.valcir.product_catalog.product.domain.models.Product;
import br.com.valcir.product_catalog.product.domain.ports.BrandRepository;
import br.com.valcir.product_catalog.product.domain.ports.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateProductUseCase {
    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public Product execute(CreateProductDTO data){
        Boolean hasBrand = brandRepository.exists(data.brandId());

        if(!hasBrand) {
            throw new BrandNotFoundExeception(data.brandId());
        }

        return productRepository.save(Product.create(
            data.brandId(),
            data.name(),
            data.description(),
            true
        ));
    }
}
