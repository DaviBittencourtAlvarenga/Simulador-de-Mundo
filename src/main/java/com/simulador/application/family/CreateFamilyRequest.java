package com.simulador.application.family;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateFamilyRequest(
        @NotBlank
        @Size(max = 80)
        String name,

        Long founderId,

        @NotNull
        Long originCityId,

        @NotNull
        Long currentCityId,

        @NotNull
        @Min(0)
        Integer wealth,

        @NotNull
        @Min(-100)
        @Max(100)
        Integer reputation
) {
}
