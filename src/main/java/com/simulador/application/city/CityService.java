package com.simulador.application.city;

import com.simulador.application.event.EventRecorder;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.domain.city.City;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.city.CityRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final WorldRepository worldRepository;
    private final EventRecorder eventRecorder;

    public CityService(CityRepository cityRepository, WorldRepository worldRepository, EventRecorder eventRecorder) {
        this.cityRepository = cityRepository;
        this.worldRepository = worldRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public CityResponse create(Long worldId, CreateCityRequest request) {
        World world = worldRepository.findById(worldId)
                .orElseThrow(() -> new WorldNotFoundException(worldId));

        City city = City.create(
                world,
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
