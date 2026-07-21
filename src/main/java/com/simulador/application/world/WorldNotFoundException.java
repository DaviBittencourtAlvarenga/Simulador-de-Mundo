package com.simulador.application.world;

public class WorldNotFoundException extends RuntimeException {

    public WorldNotFoundException(Long id) {
        super("World not found: " + id);
    }
}
