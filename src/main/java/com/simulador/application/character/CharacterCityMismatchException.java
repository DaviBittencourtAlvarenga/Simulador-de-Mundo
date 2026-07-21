package com.simulador.application.character;

public class CharacterCityMismatchException extends RuntimeException {

    public CharacterCityMismatchException(Long cityId, Long worldId) {
        super("City " + cityId + " does not belong to world " + worldId);
    }
}
