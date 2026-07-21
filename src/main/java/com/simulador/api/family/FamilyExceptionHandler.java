package com.simulador.api.family;

import com.simulador.application.family.FamilyCityMismatchException;
import com.simulador.application.family.FamilyFounderMismatchException;
import com.simulador.application.family.FamilyNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class FamilyExceptionHandler {

    @ExceptionHandler(FamilyNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleFamilyNotFound(FamilyNotFoundException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    @ExceptionHandler({FamilyCityMismatchException.class, FamilyFounderMismatchException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidFamilyRequest(RuntimeException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    public record ErrorResponse(String message) {
    }
}
