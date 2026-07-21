package com.simulador.application.profession;

public class ProfessionNotFoundException extends RuntimeException {

    public ProfessionNotFoundException(Long id) {
        super("Profession not found: " + id);
    }
}
