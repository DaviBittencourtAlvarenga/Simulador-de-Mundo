package com.simulador.application.profession;

import com.simulador.domain.profession.Profession;

public record ProfessionResponse(
        Long id,
        String name,
        String category,
        Integer averageIncome,
        Integer minimumAge
) {

    public static ProfessionResponse from(Profession profession) {
        return new ProfessionResponse(
                profession.getId(),
                profession.getName(),
                profession.getCategory(),
                profession.getAverageIncome(),
                profession.getMinimumAge()
        );
    }
}
