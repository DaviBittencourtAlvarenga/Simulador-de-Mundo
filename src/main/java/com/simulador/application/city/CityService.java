package com.simulador.application.city;

import com.simulador.application.event.EventRecorder;
import com.simulador.application.region.RegionNotFoundException;
import com.simulador.application.region.RegionWorldMismatchException;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.domain.city.City;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.region.Region;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.city.CityRepository;
import com.simulador.infrastructure.persistence.region.RegionRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final WorldRepository worldRepository;
    private final RegionRepository regionRepository;
    private final EventRecorder eventRecorder;

    public CityService(
            CityRepository cityRepository,
            WorldRepository worldRepository,
            RegionRepository regionRepository,
            EventRecorder eventRecorder
    ) {
        this.cityRepository = cityRepository;
        this.worldRepository = worldRepository;
        this.regionRepository = regionRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public CityResponse create(Long worldId, CreateCityRequest request) {
        World world = worldRepository.findById(worldId)
                .orElseThrow(() -> new WorldNotFoundException(worldId));
        Region mapRegion = findOptionalRegion(request.regionId(), worldId);

        City city = City.create(
                world,
                mapRegion,
                request.name(),
                request.region(),
                request.foundingYear(),
                request.population(),
                request.wealth(),
                request.security(),
                request.availableFood(),
                request.populationCapacity()
        );

        City savedCity = cityRepository.save(city);
        eventRecorder.record(
                world,
                null,
                savedCity,
                null,
                EventType.CITY_FOUNDED,
                "Cidade fundada",
                "A cidade de " + savedCity.getName() + " foi fundada na regiao " + savedCity.getRegion() + ".",
                50,
                EventVisibility.PUBLIC,
                "CityService"
        );
        return CityResponse.from(savedCity);
    }

    private Region findOptionalRegion(Long regionId, Long worldId) {
        if (regionId == null) {
            return null;
        }

        Region region = regionRepository.findById(regionId)
                .orElseThrow(() -> new RegionNotFoundException(regionId));

        if (!region.getWorldId().equals(worldId)) {
            throw new RegionWorldMismatchException(regionId, worldId);
        }

        return region;
    }

    @Transactional(readOnly = true)
    public List<CityResponse> findByWorld(Long worldId) {
        if (!worldRepository.existsById(worldId)) {
            throw new WorldNotFoundException(worldId);
        }

        return cityRepository.findByWorldId(worldId)
                .stream()
                .map(CityResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public CityResponse findById(Long id) {
        return cityRepository.findById(id)
                .map(CityResponse::from)
                .orElseThrow(() -> new CityNotFoundException(id));
    }
}
