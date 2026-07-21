package com.simulador.simulation.death;

import com.simulador.application.event.EventRecorder;
import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.character.LifeStatus;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.character.CharacterRepository;
import java.util.List;
import java.util.Random;
import org.springframework.stereotype.Service;

@Service
public class NaturalDeathProcessor {

    private final CharacterRepository characterRepository;
    private final EventRecorder eventRecorder;

    public NaturalDeathProcessor(CharacterRepository characterRepository, EventRecorder eventRecorder) {
        this.characterRepository = characterRepository;
        this.eventRecorder = eventRecorder;
    }

    public int process(World world) {
        List<CharacterEntity> aliveCharacters = characterRepository.findByWorldIdAndLifeStatus(
                world.getId(),
                LifeStatus.ALIVE
        );

        int deaths = 0;
        for (CharacterEntity character : aliveCharacters) {
            if (shouldDie(world, character)) {
                character.die(world.getCurrentYear());
                characterRepository.save(character);
                recordDeath(world, character);
                deaths++;
            }
        }

        return deaths;
    }

    private boolean shouldDie(World world, CharacterEntity character) {
        int age = character.getAgeAtYear(world.getCurrentYear());
        double chance = naturalDeathChance(age, character.getHealth());
        Random random = new Random(world.getRandomSeed() ^ (world.getCurrentYear() * 1_000_003L) ^ character.getId());
        return random.nextDouble() < chance;
    }

    private double naturalDeathChance(int age, int health) {
        double ageChance;

        if (age < 50) {
            ageChance = 0.002;
        } else if (age < 60) {
            ageChance = 0.01;
        } else if (age < 70) {
            ageChance = 0.03;
        } else if (age < 80) {
            ageChance = 0.08;
        } else if (age < 90) {
            ageChance = 0.18;
        } else {
            ageChance = 0.35;
        }

        double healthPenalty = (100 - health) / 500.0;
        return Math.min(0.90, ageChance + healthPenalty);
    }

    private void recordDeath(World world, CharacterEntity character) {
        eventRecorder.record(
                world,
                character,
                character.getCity(),
                null,
                EventType.CHARACTER_DIED,
                "Personagem morreu",
                character.getFullName() + " morreu aos " + character.getAgeAtYear(world.getCurrentYear()) + " anos.",
                40,
                EventVisibility.REGIONAL,
                "NaturalDeathProcessor"
        );
    }
}
