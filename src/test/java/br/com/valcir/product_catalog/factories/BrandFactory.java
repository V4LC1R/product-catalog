package br.com.valcir.product_catalog.factories;

import br.com.valcir.product_catalog.product.domain.models.Brand;
import br.com.valcir.product_catalog.product.domain.ports.BrandRepository;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.stereotype.Component;

import java.util.Optional;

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
