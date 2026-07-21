package com.simulador.application.character;

import com.simulador.application.city.CityNotFoundException;
import com.simulador.application.event.EventRecorder;
import com.simulador.application.profession.ProfessionNotFoundException;
import com.simulador.application.world.WorldNotFoundException;
import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.character.Personality;
import com.simulador.domain.city.City;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.profession.Profession;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.character.CharacterRepository;
import com.simulador.infrastructure.persistence.city.CityRepository;
import com.simulador.infrastructure.persistence.profession.ProfessionRepository;
import com.simulador.infrastructure.persistence.world.WorldRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final WorldRepository worldRepository;
    private final CityRepository cityRepository;
    private final ProfessionRepository professionRepository;
    private final EventRecorder eventRecorder;

    public CharacterService(
            CharacterRepository characterRepository,
            WorldRepository worldRepository,
            CityRepository cityRepository,
            ProfessionRepository professionRepository,
            EventRecorder eventRecorder
    ) {
        this.characterRepository = characterRepository;
        this.worldRepository = worldRepository;
        this.cityRepository = cityRepository;
        this.professionRepository = professionRepository;
        this.eventRecorder = eventRecorder;
    }

    @Transactional
    public CharacterResponse create(Long worldId, CreateCharacterRequest request) {
        World world = worldRepository.findById(worldId)
                .orElseThrow(() -> new WorldNotFoundException(worldId));

        if (request.birthYear() > world.getCurrentYear()) {
            throw new InvalidBirthYearException(request.birthYear(), world.getCurrentYear());
        }

        City city = cityRepository.findById(request.cityId())
                .orElseThrow(() -> new CityNotFoundException(request.cityId()));

        if (!city.getWorldId().equals(worldId)) {
            throw new CharacterCityMismatchException(request.cityId(), worldId);
        }

        Profession profession = null;
        if (request.professionId() != null) {
            profession = professionRepository.findById(request.professionId())
                    .orElseThrow(() -> new ProfessionNotFoundException(request.professionId()));
        }

        CharacterEntity character = CharacterEntity.create(
                world,
                city,
                profession,
                request.firstName(),
                request.lastName(),
                request.sex(),
                request.species(),
                request.birthYear(),
                request.wealth(),
                request.health(),
                request.fertility(),
                toPersonality(request.personality())
        );

        CharacterEntity savedCharacter = characterRepository.save(character);
        eventRecorder.record(
                world,
                savedCharacter,
                city,
                null,
                EventType.CHARACTER_CREATED,
                "Personagem criado",
                savedCharacter.getFullName() + " passou a existir em " + city.getName() + ".",
                20,
                EventVisibility.REGIONAL,
                "CharacterService"
        );
        return CharacterResponse.from(savedCharacter);
    }

    @Transactional(readOnly = true)
    public List<CharacterResponse> findByWorld(Long worldId) {
        if (!worldRepository.existsById(worldId)) {
            throw new WorldNotFoundException(worldId);
        }

        return characterRepository.findByWorldId(worldId)
                .stream()
                .map(CharacterResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public CharacterResponse findById(Long id) {
        return characterRepository.findById(id)
                .map(CharacterResponse::from)
                .orElseThrow(() -> new CharacterNotFoundException(id));
    }

    @Transactional
    public CharacterResponse updateFamilyLinks(Long id, UpdateFamilyLinksRequest request) {
        CharacterEntity character = characterRepository.findById(id)
                .orElseThrow(() -> new CharacterNotFoundException(id));

        CharacterEntity father = findRelative(request.fatherId());
        CharacterEntity mother = findRelative(request.motherId());
        CharacterEntity spouse = findRelative(request.spouseId());

        validateRelative("Father", character, father);
        validateRelative("Mother", character, mother);
        validateRelative("Spouse", character, spouse);

        if (father != null && mother != null && father.getId().equals(mother.getId())) {
            throw new InvalidFamilyLinkException("Father and mother cannot be the same character");
        }

        if (father != null && father.getBirthYear() >= character.getBirthYear()) {
            throw new InvalidFamilyLinkException("Father must be older than the character");
        }

        if (mother != null && mother.getBirthYear() >= character.getBirthYear()) {
            throw new InvalidFamilyLinkException("Mother must be older than the character");
        }

        character.updateFamilyLinks(father, mother, spouse);

        if (spouse != null) {
            spouse.updateFamilyLinks(spouse.getFather(), spouse.getMother(), character);
            characterRepository.save(spouse);
        }

        CharacterEntity savedCharacter = characterRepository.save(character);
        eventRecorder.record(
                savedCharacter.getWorld(),
                savedCharacter,
                null,
                null,
                EventType.FAMILY_LINK_UPDATED,
                "Vinculos familiares atualizados",
                "Os vinculos familiares de " + savedCharacter.getFullName() + " foram atualizados.",
                10,
                EventVisibility.PRIVATE,
                "CharacterService"
        );
        return CharacterResponse.from(savedCharacter);
    }

    private Personality toPersonality(PersonalityRequest request) {
        return new Personality(
                request.courage(),
                request.ambition(),
                request.empathy(),
                request.aggressiveness(),
                request.loyalty(),
                request.greed(),
                request.sociability(),
                request.religiosity(),
                request.intelligence(),
                request.discipline()
        );
    }

    private CharacterEntity findRelative(Long relativeId) {
        if (relativeId == null) {
            return null;
        }

        return characterRepository.findById(relativeId)
                .orElseThrow(() -> new CharacterNotFoundException(relativeId));
    }

    private void validateRelative(String role, CharacterEntity character, CharacterEntity relative) {
        if (relative == null) {
            return;
        }

        if (character.getId().equals(relative.getId())) {
            throw new InvalidFamilyLinkException(role + " cannot be the same character");
        }

        if (!character.getWorldId().equals(relative.getWorldId())) {
            throw new InvalidFamilyLinkException(role + " must belong to the same world");
        }
    }
}
