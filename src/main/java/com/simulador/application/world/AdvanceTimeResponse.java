package com.simulador.application.world;

public record AdvanceTimeResponse(
        Long worldId,
        Integer previousYear,
        Integer currentYear,
        Integer yearsAdvanced,
        Integer births,
        Integer deaths,
        Integer marriages,
        Integer migrations,
        Integer eventsCreated
) {
}
