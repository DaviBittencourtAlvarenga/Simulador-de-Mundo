package com.simulador.application.profession;

public class ProfessionAlreadyExistsException extends RuntimeException {

    public ProfessionAlreadyExistsException(String name) {
        super("Profession already exists: " + name);
    }
}
