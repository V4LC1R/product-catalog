package br.com.valcir.product_catalog.shared.presentation.execeptions;

import br.com.valcir.product_catalog.shared.core.application.exceptions.ApplicationException;
import br.com.valcir.product_catalog.shared.core.application.exceptions.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.EnumMap;
import java.util.Map;

import org.springframework.http.HttpStatus;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final EnumMap<ErrorCode,HttpStatus> errorAndStatus = new EnumMap<>(Map.of(
            ErrorCode.CONFLICT, HttpStatus.CONFLICT,
            ErrorCode.NOT_FOUND, HttpStatus.NOT_FOUND,
            ErrorCode.INVALID_ARGUMENT, HttpStatus.BAD_REQUEST
    ));

    @ExceptionHandler(ApplicationException.class)
    public ProblemDetail handle(ApplicationException ex, HttpServletRequest request){
        HttpStatus status = errorAndStatus.get(ex.getErrorCode());

        if(status==null) {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }

        ProblemDetail detail = ProblemDetail.forStatus(status);

        detail.setInstance(URI.create(request.getRequestURI()));
        detail.setTitle(status.getReasonPhrase());

        detail.setDetail(ex.getMessage());

        return detail;
    }

}
