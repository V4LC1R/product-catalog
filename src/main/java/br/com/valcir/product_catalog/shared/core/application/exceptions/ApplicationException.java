package br.com.valcir.product_catalog.shared.core.application.exceptions;

public class ApplicationException extends RuntimeException{
    private final ErrorCode errorCode;

    protected ApplicationException(String message, ErrorCode errorCode){
        super(message);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode(){
        return this.errorCode;
    }
}
