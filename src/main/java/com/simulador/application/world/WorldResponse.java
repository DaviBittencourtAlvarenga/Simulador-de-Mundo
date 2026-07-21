package com.simulador.application.world;

import com.simulador.domain.world.World;
import com.simulador.domain.world.WorldStatus;
import java.time.LocalDate;

public record WorldResponse(
        Long id,
        String name,
        Integer currentYear,
        LocalDate currentDate,
        Long randomSeed,
        WorldStatus status
) {

    public static WorldResponse from(World world) {
        return new WorldResponse(
                world.getId(),
                world.getName(),
                world.getCurrentYear(),
                world.getCurrentDate(),
                world.getRandomSeed(),
                world.getStatus()
        );
    }
}
