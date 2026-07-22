package com.simulador.application.region;

import com.simulador.application.continent.ContinentNotFoundException;
import com.simulador.application.event.EventRecorder;
import com.simulador.domain.continent.Continent;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.region.Region;
import com.simulador.infrastructure.persistence.continent.ContinentRepository;
import com.simulador.infrastructure.persistence.region.RegionRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegionService {

    private final RegionRepository regionRepository;
    private final ContinentRepository continentRepository;
    private final EventRecorder eventRecorder;

    public RegionService(
            RegionRepository regionRepository,
            ContinentRepository continentRepository,
            EventRecorder eventRecorder
    ) {
        this.regionRepository = regionRepository;
        this.continentRepository = continentRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public RegionResponse create(Long continentId, CreateRegionRequest request) {
        Continent continent = continentRepository.findById(continentId)
                .orElseThrow(() -> new ContinentNotFoundException(continentId));

        Region region = Region.create(
                continent.getWorld(),
                continent,
                request.name(),
                request.terrainType(),
                request.discoveryStatus(),
                request.centerLatitude(),
                request.centerLongitude(),
                request.dangerLevel()
        );

        Region savedRegion = regionRepository.save(region);
        eventRecorder.record(
                savedRegion.getWorld(),
                null,
                null,
                null,
                EventType.REGION_DISCOVERED,
                "Regiao registrada",
                "A regiao " + savedRegion.getName() + " foi registrada no continente " + continent.getName() + ".",
                30,
                EventVisibility.PUBLIC,
                "RegionService"
        );

        return RegionResponse.from(savedRegion);
    }

    @Transactional(readOnly = true)
    public List<RegionResponse> findByContinent(Long continentId) {
        if (!continentRepository.existsById(continentId)) {
            throw new ContinentNotFoundException(continentId);
        }

        return regionRepository.findByContinentId(continentId)
                .stream()
                .map(RegionResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public RegionResponse findById(Long id) {
        return regionRepository.findById(id)
                .map(RegionResponse::from)
                .orElseThrow(() -> new RegionNotFoundException(id));
    }
}
