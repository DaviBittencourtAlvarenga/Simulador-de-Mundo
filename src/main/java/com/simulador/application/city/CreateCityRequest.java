package com.simulador.application.city;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCityRequest(
        @NotBlank
        @Size(max = 120)
        String name,

        @NotBlank
        @Size(max = 120)
        String region,

        Long regionId,

        @NotNull
        @Min(1)
        Integer foundingYear,

        @NotNull
        @Min(0)
        Integer population,

        @NotNull
        @Min(0)
        @Max(100)
        Integer wealth,

        @NotNull
        @Min(0)
        @Max(100)
        Integer security,

        @NotNull
        @Min(0)
        Integer availableFood,

        @NotNull
        @Min(1)
        Integer populationCapacity
) {
}
