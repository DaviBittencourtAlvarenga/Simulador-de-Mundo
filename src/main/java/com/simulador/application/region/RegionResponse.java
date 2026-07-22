package com.simulador.application.region;

import com.simulador.domain.region.Region;

public record RegionResponse(
        Long id,
        Long worldId,
        Long continentId,
        String name,
        String terrainType,
        String discoveryStatus,
        Double centerLatitude,
        Double centerLongitude,
        Integer dangerLevel
) {

    public static RegionResponse from(Region region) {
        return new RegionResponse(
                region.getId(),
                region.getWorldId(),
                region.getContinentId(),
                region.getName(),
                region.getTerrainType(),
                region.getDiscoveryStatus(),
                region.getCenterLatitude(),
                region.getCenterLongitude(),
                region.getDangerLevel()
        );
    }
}
