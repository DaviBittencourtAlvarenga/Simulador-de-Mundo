package com.simulador.application.region;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateRegionRequest(
        @NotBlank
        @Size(max = 120)
        String name,

        @NotBlank
        @Size(max = 60)
        String terrainType,

        @NotBlank
        @Size(max = 30)
        String discoveryStatus,

        @NotNull
        @DecimalMin("-90.0")
        @DecimalMax("90.0")
        Double centerLatitude,

        @NotNull
        @DecimalMin("-180.0")
        @DecimalMax("180.0")
        Double centerLongitude,

        @NotNull
        @Min(0)
        @Max(100)
        Integer dangerLevel
) {
}
