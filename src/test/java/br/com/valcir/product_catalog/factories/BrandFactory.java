package br.com.valcir.product_catalog.factories;

import br.com.valcir.product_catalog.product.core.domain.models.Brand;
import br.com.valcir.product_catalog.product.core.application.ports.out.BrandRepository;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BrandFactory {
    private final BrandRepository repository;
    private static final Faker faker = new Faker();

    public Brand create(String name){
        Brand brand = Brand.create(name);
        return repository.save(brand);
    }

    public Brand create(){
        return create(
            faker.commerce().brand()
        );
    }
}
