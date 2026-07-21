package com.simulador.application.city;

public class CityNotFoundException extends RuntimeException {

    public CityNotFoundException(Long id) {
        super("City not found: " + id);
    }
}
