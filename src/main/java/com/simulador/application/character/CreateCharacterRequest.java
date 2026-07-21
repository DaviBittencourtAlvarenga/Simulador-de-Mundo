package com.simulador.application.character;

import com.simulador.domain.character.CharacterSex;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCharacterRequest(
        @NotNull
        Long cityId,

        Long professionId,

        @NotBlank
        @Size(max = 80)
        String firstName,

        @NotBlank
        @Size(max = 80)
        String lastName,

        @NotNull
        CharacterSex sex,

        @NotBlank
        @Size(max = 40)
        String species,

        @NotNull
        @Min(1)
        Integer birthYear,

        @NotNull
        @Min(0)
        Integer wealth,

        @NotNull
        @Min(0)
        @Max(100)
        Integer health,

        @NotNull
        @Min(0)
        @Max(100)
        Integer fertility,

        @NotNull
        @Valid
        PersonalityRequest personality
) {
}
