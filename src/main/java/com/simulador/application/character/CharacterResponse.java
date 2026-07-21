package com.simulador.application.character;

import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.character.CharacterSex;
import com.simulador.domain.character.LifeStatus;

public record CharacterResponse(
        Long id,
        Long worldId,
        Long cityId,
        String cityName,
        Long professionId,
        String professionName,
        Long familyId,
        String familyName,
        Long fatherId,
        String fatherName,
        Long motherId,
        String motherName,
        Long spouseId,
        String spouseName,
        String firstName,
        String lastName,
        String fullName,
        CharacterSex sex,
        String species,
        Integer birthYear,
        Integer deathYear,
        Integer age,
        LifeStatus lifeStatus,
        Integer wealth,
        Integer health,
        Integer fertility,
        PersonalityResponse personality
) {

    public static CharacterResponse from(CharacterEntity character) {
        int referenceYear = character.getDeathYear() == null
                ? character.getWorldCurrentYear()
                : character.getDeathYear();

        return new CharacterResponse(
                character.getId(),
                character.getWorldId(),
                character.getCityId(),
                character.getCityName(),
                character.getProfessionId(),
                character.getProfessionName(),
                character.getFamilyId(),
                character.getFamilyName(),
                character.getFatherId(),
                character.getFatherName(),
                character.getMotherId(),
                character.getMotherName(),
                character.getSpouseId(),
                character.getSpouseName(),
                character.getFirstName(),
                character.getLastName(),
                character.getFullName(),
                character.getSex(),
                character.getSpecies(),
                character.getBirthYear(),
                character.getDeathYear(),
                referenceYear - character.getBirthYear(),
                character.getLifeStatus(),
                character.getWealth(),
                character.getHealth(),
                character.getFertility(),
                PersonalityResponse.from(character.getPersonality())
        );
    }
}
