package com.simulador.application.event;

import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.event.HistoricalEvent;

public record EventResponse(
        Long id,
        Long worldId,
        Long characterId,
        String characterName,
        Long cityId,
        String cityName,
        Long familyId,
        String familyName,
        EventType type,
        String title,
        String description,
        Integer eventYear,
        Integer importance,
        EventVisibility visibility,
        String source
) {

    public static EventResponse from(HistoricalEvent event) {
        return new EventResponse(
                event.getId(),
                event.getWorldId(),
                event.getCharacterId(),
                event.getCharacterName(),
                event.getCityId(),
                event.getCityName(),
                event.getFamilyId(),
                event.getFamilyName(),
                event.getType(),
                event.getTitle(),
                event.getDescription(),
                event.getEventYear(),
                event.getImportance(),
                event.getVisibility(),
                event.getSource()
        );
    }
}
