package com.simulador.application.family;

import com.simulador.application.character.CharacterNotFoundException;
import com.simulador.application.city.CityNotFoundException;
import com.simulador.application.event.EventRecorder;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.city.City;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.family.Family;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.character.CharacterRepository;
import com.simulador.infrastructure.persistence.city.CityRepository;
import com.simulador.infrastructure.persistence.family.FamilyRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FamilyService {

    private final FamilyRepository familyRepository;
    private final WorldRepository worldRepository;
    private final CityRepository cityRepository;
    private final CharacterRepository characterRepository;
    private final EventRecorder eventRecorder;

    public FamilyService(
            FamilyRepository familyRepository,
            WorldRepository worldRepository,
            CityRepository cityRepository,
            CharacterRepository characterRepository,
            EventRecorder eventRecorder
    ) {
        this.familyRepository = familyRepository;
        this.worldRepository = worldRepository;
        this.cityRepository = cityRepository;
        this.characterRepository = characterRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public FamilyResponse create(Long worldId, CreateFamilyRequest request) {
        World world = worldRepository.findById(worldId)
                .orElseThrow(() -> new WorldNotFoundException(worldId));

        City originCity = findCityInsideWorld(request.originCityId(), worldId);
        City currentCity = findCityInsideWorld(request.currentCityId(), worldId);
        CharacterEntity founder = findFounderInsideWorld(request.founderId(), worldId);

        Family family = Family.create(
                world,
                founder,
                originCity,
                currentCity,
                request.name(),
                request.wealth(),
                request.reputation()
        );

        Family savedFamily = familyRepository.save(family);

        if (founder != null) {
            founder.assignFamily(savedFamily);
            characterRepository.save(founder);
        }

        eventRecorder.record(
                world,
                founder,
                currentCity,
                savedFamily,
                EventType.FAMILY_CREATED,
                "Familia criada",
                "A familia " + savedFamily.getName() + " foi formada em " + currentCity.getName() + ".",
                30,
                EventVisibility.REGIONAL,
                "FamilyService"
        );

        return FamilyResponse.from(savedFamily);
    }

    @Transactional(readOnly = true)
    public List<FamilyResponse> findByWorld(Long worldId) {
        if (!worldRepository.existsById(worldId)) {
            throw new WorldNotFoundException(worldId);
        }

        return familyRepository.findByWorldId(worldId)
                .stream()
                .map(FamilyResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public FamilyResponse findById(Long id) {
        return familyRepository.findById(id)
                .map(FamilyResponse::from)
                .orElseThrow(() -> new FamilyNotFoundException(id));
    }

    private City findCityInsideWorld(Long cityId, Long worldId) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new CityNotFoundException(cityId));

        if (!city.getWorldId().equals(worldId)) {
            throw new FamilyCityMismatchException(cityId, worldId);
        }

        return city;
    }

    private CharacterEntity findFounderInsideWorld(Long founderId, Long worldId) {
        if (founderId == null) {
            return null;
        }

        CharacterEntity founder = characterRepository.findById(founderId)
                .orElseThrow(() -> new CharacterNotFoundException(founderId));

        if (!founder.getWorldId().equals(worldId)) {
            throw new FamilyFounderMismatchException(founderId, worldId);
        }

        return founder;
    }
}
