package com.simulador.application.character;

public class CharacterNotFoundException extends RuntimeException {

    public CharacterNotFoundException(Long id) {
        super("Character not found: " + id);
    }
}
