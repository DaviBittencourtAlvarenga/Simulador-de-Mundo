package com.simulador.application.family;

public class FamilyFounderMismatchException extends RuntimeException {

    public FamilyFounderMismatchException(Long founderId, Long worldId) {
        super("Founder " + founderId + " does not belong to world " + worldId);
    }
}
