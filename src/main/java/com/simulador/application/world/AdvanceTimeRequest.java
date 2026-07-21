package com.simulador.application.world;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AdvanceTimeRequest(
        @NotNull
        @Min(1)
        @Max(100)
        Integer years
) {
}
