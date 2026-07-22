package com.simulador.application.continent;

import com.simulador.application.event.EventRecorder;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.domain.continent.Continent;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.continent.ContinentRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContinentService {

    private final ContinentRepository continentRepository;
    private final WorldRepository worldRepository;
    private final EventRecorder eventRecorder;

    public ContinentService(
            ContinentRepository continentRepository,
            WorldRepository worldRepository,
            EventRecorder eventRecorder
    ) {
        this.continentRepository = continentRepository;
        this.worldRepository = worldRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public ContinentResponse create(Long worldId, CreateContinentRequest request) {
        World world = worldRepository.findById(worldId)
                .orElseThrow(() -> new WorldNotFoundException(worldId));

        Continent continent = Continent.create(
                world,
                request.name(),
                request.discoveryStatus(),
                request.centerLatitude(),
                request.centerLongitude(),
                request.mapScale()
        );

        Continent savedContinent = continentRepository.save(continent);
        eventRecorder.record(
                world,
                null,
                null,
                null,
                EventType.CONTINENT_DISCOVERED,
                "Continente registrado",
                "O continente " + savedContinent.getName() + " foi registrado no mapa do mundo.",
                40,
                EventVisibility.PUBLIC,
                "ContinentService"
        );

        return ContinentResponse.from(savedContinent);
    }

    @Transactional(readOnly = true)
    public List<ContinentResponse> findByWorld(Long worldId) {
        if (!worldRepository.existsById(worldId)) {
            throw new WorldNotFoundException(worldId);
        }

        return continentRepository.findByWorldId(worldId)
                .stream()
                .map(ContinentResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ContinentResponse findById(Long id) {
        return continentRepository.findById(id)
                .map(ContinentResponse::from)
                .orElseThrow(() -> new ContinentNotFoundException(id));
    }
}
