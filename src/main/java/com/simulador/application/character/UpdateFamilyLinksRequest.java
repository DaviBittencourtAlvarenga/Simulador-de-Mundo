package com.simulador.application.character;

public record UpdateFamilyLinksRequest(
        Long fatherId,
        Long motherId,
        Long spouseId
) {
}
