package com.simulador.application.event;

import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.city.City;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.event.HistoricalEvent;
import com.simulador.domain.family.Family;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.event.HistoricalEventRepository;
import org.springframework.stereotype.Service;

@Service
public class EventRecorder {

    private final HistoricalEventRepository historicalEventRepository;

    public EventRecorder(HistoricalEventRepository historicalEventRepository) {
        this.historicalEventRepository = historicalEventRepository;
    }

    public void record(
            World world,
            CharacterEntity character,
            City city,
            Family family,
            EventType type,
            String title,
            String description,
            Integer importance,
            EventVisibility visibility,
            String source
    ) {
        HistoricalEvent event = HistoricalEvent.create(
                world,
                character,
                city,
                family,
                type,
                title,
                description,
                world.getCurrentYear(),
                importance,
                visibility,
                source
        );

        historicalEventRepository.save(event);
    }
}
