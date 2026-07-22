package com.simulador.application.continent;

public class ContinentNotFoundException extends RuntimeException {

    public ContinentNotFoundException(Long id) {
        super("Continent not found: " + id);
    }
}
