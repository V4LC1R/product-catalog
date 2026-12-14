package br.com.valcir.product_catalog.product.core.application.execeptions;

import br.com.valcir.product_catalog.shared.core.application.exceptions.ApplicationException;
import br.com.valcir.product_catalog.shared.core.application.exceptions.ErrorCode;

public class InvalidProductException extends ApplicationException {
    public InvalidProductException(String message) {
        super(message, ErrorCode.INVALID_ARGUMENT);
    }
}
