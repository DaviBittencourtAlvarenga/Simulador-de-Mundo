package com.simulador.api.character;

import com.simulador.application.character.CharacterCityMismatchException;
import com.simulador.application.character.CharacterNotFoundException;
import com.simulador.application.character.InvalidBirthYearException;
import com.simulador.application.character.InvalidFamilyLinkException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CharacterExceptionHandler {

    @ExceptionHandler(CharacterNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleCharacterNotFound(CharacterNotFoundException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    @ExceptionHandler({
            CharacterCityMismatchException.class,
            InvalidBirthYearException.class,
            InvalidFamilyLinkException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidCharacterRequest(RuntimeException exception) {
        return new ErrorResponse(exception.getMessage());
    }

    public record ErrorResponse(String message) {
    }
}
