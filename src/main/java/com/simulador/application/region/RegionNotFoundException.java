package com.simulador.application.region;

public class RegionNotFoundException extends RuntimeException {

    public RegionNotFoundException(Long id) {
        super("Region not found: " + id);
    }
}
