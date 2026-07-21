package com.simulador.application.character;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PersonalityRequest(
        @NotNull @Min(0) @Max(100) Integer courage,
        @NotNull @Min(0) @Max(100) Integer ambition,
        @NotNull @Min(0) @Max(100) Integer empathy,
        @NotNull @Min(0) @Max(100) Integer aggressiveness,
        @NotNull @Min(0) @Max(100) Integer loyalty,
        @NotNull @Min(0) @Max(100) Integer greed,
        @NotNull @Min(0) @Max(100) Integer sociability,
        @NotNull @Min(0) @Max(100) Integer religiosity,
        @NotNull @Min(0) @Max(100) Integer intelligence,
        @NotNull @Min(0) @Max(100) Integer discipline
) {
}
