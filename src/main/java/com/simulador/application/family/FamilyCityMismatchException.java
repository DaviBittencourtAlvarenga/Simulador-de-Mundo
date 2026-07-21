package com.simulador.application.family;

public class FamilyCityMismatchException extends RuntimeException {

    public FamilyCityMismatchException(Long cityId, Long worldId) {
        super("City " + cityId + " does not belong to world " + worldId);
    }
}
