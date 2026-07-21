package com.simulador.application.world;

import com.simulador.application.event.EventRecorder;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import com.simulador.simulation.birth.BirthProcessor;
import com.simulador.simulation.death.NaturalDeathProcessor;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorldService {

    private final WorldRepository worldRepository;
    private final EventRecorder eventRecorder;
    private final BirthProcessor birthProcessor;
    private final NaturalDeathProcessor naturalDeathProcessor;

    public WorldService(
            WorldRepository worldRepository,
            EventRecorder eventRecorder,
            BirthProcessor birthProcessor,
            NaturalDeathProcessor naturalDeathProcessor
    ) {
        this.worldRepository = worldRepository;
        this.eventRecorder = eventRecorder;
        this.birthProcessor = birthProcessor;
        this.naturalDeathProcessor = naturalDeathProcessor;
    }

    @Transactional
    public WorldResponse create(CreateWorldRequest request) {
        World world = World.create(request.name(), request.initialYear(), request.randomSeed());
        World savedWorld = worldRepository.save(world);
        eventRecorder.record(
                savedWorld,
                null,
                null,
                null,
                EventType.WORLD_CREATED,
                "Mundo criado",
                "O mundo " + savedWorld.getName() + " foi criado no ano " + savedWorld.getCurrentYear() + ".",
                80,
                EventVisibility.PUBLIC,
                "WorldService"
        );
        return WorldResponse.from(savedWorld);
    }

    @Transactional(readOnly = true)
    public List<WorldResponse> findAll() {
        return worldRepository.findAll()
                .stream()
                .map(WorldResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public WorldResponse findById(Long id) {
        return worldRepository.findById(id)
                .map(WorldResponse::from)
                .orElseThrow(() -> new WorldNotFoundException(id));
    }

    @Transactional
    public AdvanceTimeResponse advanceTime(Long id, AdvanceTimeRequest request) {
        World world = worldRepository.findById(id)
                .orElseThrow(() -> new WorldNotFoundException(id));

        Integer previousYear = world.getCurrentYear();
        int births = 0;
        int deaths = 0;

        for (int year = 0; year < request.years(); year++) {
            world.advanceYears(1);
            worldRepository.save(world);
            deaths += naturalDeathProcessor.process(world);
            births += birthProcessor.process(world);
        }

        eventRecorder.record(
                world,
                null,
                null,
                null,
                EventType.TIME_ADVANCED,
                "Tempo avancou",
                "O mundo " + world.getName() + " avancou de " + previousYear
                        + " para " + world.getCurrentYear() + ".",
                15,
                EventVisibility.PUBLIC,
                "WorldService"
        );

        return new AdvanceTimeResponse(
                world.getId(),
                previousYear,
                world.getCurrentYear(),
                request.years(),
                births,
                deaths,
                0,
                0,
                births + deaths + 1
        );
    }
}
