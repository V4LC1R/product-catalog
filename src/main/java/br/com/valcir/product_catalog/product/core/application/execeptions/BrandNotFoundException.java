package br.com.valcir.product_catalog.product.core.application.execeptions;

import br.com.valcir.product_catalog.product.core.domain.exceptions.BrandException;
import br.com.valcir.product_catalog.shared.core.application.exceptions.ApplicationException;
import br.com.valcir.product_catalog.shared.core.application.exceptions.ErrorCode;

import java.util.UUID;

public class BrandNotFoundException extends ApplicationException {
    public BrandNotFoundException(UUID brandId) {
        super("Brand not found id:"+brandId, ErrorCode.NOT_FOUND);
    }
}
