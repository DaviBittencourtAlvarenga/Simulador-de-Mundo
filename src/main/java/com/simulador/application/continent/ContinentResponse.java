package com.simulador.application.continent;

import com.simulador.domain.continent.Continent;

public record ContinentResponse(
        Long id,
        Long worldId,
        String name,
        String discoveryStatus,
        Double centerLatitude,
        Double centerLongitude,
        Double mapScale
) {

    public static ContinentResponse from(Continent continent) {
        return new ContinentResponse(
                continent.getId(),
                continent.getWorldId(),
                continent.getName(),
                continent.getDiscoveryStatus(),
                continent.getCenterLatitude(),
                continent.getCenterLongitude(),
                continent.getMapScale()
        );
    }
}
