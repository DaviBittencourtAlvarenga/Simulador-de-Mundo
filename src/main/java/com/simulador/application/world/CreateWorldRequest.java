package com.simulador.application.world;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateWorldRequest(
        @NotBlank
        @Size(max = 120)
        String name,

        @NotNull
        @Min(1)
        Integer initialYear,

        @NotNull
        Long randomSeed
) {
}
