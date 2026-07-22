package com.simulador.application.city;

import com.simulador.domain.city.City;
import com.simulador.domain.city.CityStatus;

public record CityResponse(
        Long id,
        Long worldId,
        String name,
        String region,
        Long regionId,
        Integer foundingYear,
        Integer population,
        Integer wealth,
        Integer security,
        Integer availableFood,
        Integer populationCapacity,
        CityStatus status
) {

    public static CityResponse from(City city) {
        return new CityResponse(
                city.getId(),
                city.getWorldId(),
                city.getName(),
                city.getRegion(),
                city.getRegionId(),
                city.getFoundingYear(),
                city.getPopulation(),
                city.getWealth(),
                city.getSecurity(),
                city.getAvailableFood(),
                city.getPopulationCapacity(),
                city.getStatus()
        );
    }
}
