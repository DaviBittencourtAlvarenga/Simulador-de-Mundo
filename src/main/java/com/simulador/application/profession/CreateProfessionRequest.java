package com.simulador.application.profession;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateProfessionRequest(
        @NotBlank
        @Size(max = 80)
        String name,

        @NotBlank
        @Size(max = 60)
        String category,

        @NotNull
        @Min(0)
        Integer averageIncome,

        @NotNull
        @Min(0)
        Integer minimumAge
) {
}
