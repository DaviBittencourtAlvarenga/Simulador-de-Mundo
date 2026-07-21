package com.simulador.application.event;

import com.simulador.application.character.CharacterNotFoundException;
import com.simulador.application.city.CityNotFoundException;
import com.simulador.application.family.FamilyNotFoundException;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.infrastructure.persistence.character.CharacterRepository;
import com.simulador.infrastructure.persistence.city.CityRepository;
import com.simulador.infrastructure.persistence.event.HistoricalEventRepository;
import com.simulador.infrastructure.persistence.family.FamilyRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

    private final HistoricalEventRepository historicalEventRepository;
    private final WorldRepository worldRepository;
    private final CharacterRepository characterRepository;
    private final CityRepository cityRepository;
    private final FamilyRepository familyRepository;

    public EventService(
            HistoricalEventRepository historicalEventRepository,
            WorldRepository worldRepository,
            CharacterRepository characterRepository,
            CityRepository cityRepository,
            FamilyRepository familyRepository
    ) {
        this.historicalEventRepository = historicalEventRepository;
        this.worldRepository = worldRepository;
        this.characterRepository = characterRepository;
        this.cityRepository = cityRepository;
        this.familyRepository = familyRepository;
    }

    @Transactional(readOnly = true)
    public List<EventResponse> findByWorld(Long worldId) {
        if (!worldRepository.existsById(worldId)) {
            throw new WorldNotFoundException(worldId);
        }

        return historicalEventRepository.findByWorldIdOrderByEventYearAscIdAsc(worldId)
                .stream()
                .map(EventResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EventResponse> findByCharacter(Long characterId) {
        if (!characterRepository.existsById(characterId)) {
            throw new CharacterNotFoundException(characterId);
        }

        return historicalEventRepository.findByCharacterIdOrderByEventYearAscIdAsc(characterId)
                .stream()
                .map(EventResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EventResponse> findByCity(Long cityId) {
        if (!cityRepository.existsById(cityId)) {
            throw new CityNotFoundException(cityId);
        }

        return historicalEventRepository.findByCityIdOrderByEventYearAscIdAsc(cityId)
                .stream()
                .map(EventResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<EventResponse> findByFamily(Long familyId) {
        if (!familyRepository.existsById(familyId)) {
            throw new FamilyNotFoundException(familyId);
        }

        return historicalEventRepository.findByFamilyIdOrderByEventYearAscIdAsc(familyId)
                .stream()
                .map(EventResponse::from)
                .toList();
    }
}
