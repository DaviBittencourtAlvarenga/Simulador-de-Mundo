package com.simulador.application.character;

import com.simulador.domain.character.Personality;

public record PersonalityResponse(
        Integer courage,
        Integer ambition,
        Integer empathy,
        Integer aggressiveness,
        Integer loyalty,
        Integer greed,
        Integer sociability,
        Integer religiosity,
        Integer intelligence,
        Integer discipline
) {

    public static PersonalityResponse from(Personality personality) {
        return new PersonalityResponse(
                personality.getCourage(),
                personality.getAmbition(),
                personality.getEmpathy(),
                personality.getAggressiveness(),
                personality.getLoyalty(),
                personality.getGreed(),
                personality.getSociability(),
                personality.getReligiosity(),
                personality.getIntelligence(),
                personality.getDiscipline()
        );
    }
}
