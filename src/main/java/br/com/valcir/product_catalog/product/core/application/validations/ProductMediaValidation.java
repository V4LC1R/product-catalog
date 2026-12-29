package br.com.valcir.product_catalog.product.core.application.validations;

import br.com.valcir.product_catalog.shared.support.storage.core.Enuns.MediaType;
import br.com.valcir.product_catalog.shared.support.storage.core.validation.AbstractContextMediaValidation;
import br.com.valcir.product_catalog.shared.support.storage.core.validation.MediaValidationParams;

import java.util.Map;

public class ProductMediaValidation extends AbstractContextMediaValidation {
    @Override
    public  Map<MediaType, Map<String, MediaValidationParams>> configure(){
        return Map.of(MediaType.IMAGE,
                    Map.of(
                            "jpg", new MediaValidationParams(5_000_000L,10),
                            "png", new MediaValidationParams(5_000_000L,10),
                            "jpeg", new MediaValidationParams(5_000_000L,10)
                    )
                );
    }
}
