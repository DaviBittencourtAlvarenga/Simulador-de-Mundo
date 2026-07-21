package com.simulador.application.family;

import com.simulador.domain.family.Family;
import com.simulador.domain.family.FamilyStatus;

public record FamilyResponse(
        Long id,
        Long worldId,
        String name,
        Long founderId,
        String founderName,
        Long originCityId,
        String originCityName,
        Long currentCityId,
        String currentCityName,
        Integer wealth,
        Integer reputation,
        FamilyStatus status
) {

    public static FamilyResponse from(Family family) {
        return new FamilyResponse(
                family.getId(),
                family.getWorldId(),
                family.getName(),
                family.getFounderId(),
                family.getFounderName(),
                family.getOriginCityId(),
                family.getOriginCityName(),
                family.getCurrentCityId(),
                family.getCurrentCityName(),
                family.getWealth(),
                family.getReputation(),
                family.getStatus()
        );
    }
}
