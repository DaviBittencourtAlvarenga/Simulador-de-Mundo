package com.simulador.application.character;

public class InvalidBirthYearException extends RuntimeException {

    public InvalidBirthYearException(Integer birthYear, Integer currentYear) {
        super("Birth year " + birthYear + " cannot be after current world year " + currentYear);
    }
}
