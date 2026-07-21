package com.simulador.simulation.birth;

import com.simulador.application.event.EventRecorder;
import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.character.CharacterSex;
import com.simulador.domain.character.LifeStatus;
import com.simulador.domain.character.Personality;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import com.simulador.domain.world.World;
import com.simulador.infrastructure.persistence.character.CharacterRepository;
import java.util.List;
import java.util.Random;
import org.springframework.stereotype.Service;

@Service
public class BirthProcessor {

    private static final List<String> FEMALE_NAMES = List.of("Elira", "Mara", "Seren", "Liora", "Anwen");
    private static final List<String> MALE_NAMES = List.of("Aldren", "Darion", "Torvan", "Elric", "Kael");

    private final CharacterRepository characterRepository;
    private final EventRecorder eventRecorder;

    public BirthProcessor(CharacterRepository characterRepository, EventRecorder eventRecorder) {
        this.characterRepository = characterRepository;
        this.eventRecorder = eventRecorder;
    }

    public int process(World world) {
        List<CharacterEntity> aliveCharacters = characterRepository.findByWorldIdAndLifeStatus(
                world.getId(),
                LifeStatus.ALIVE
        );

        int births = 0;
        for (CharacterEntity mother : aliveCharacters) {
            if (canTryToHaveChild(world, mother) && shouldHaveChild(world, mother)) {
                CharacterEntity child = createChild(world, mother);
                characterRepository.save(child);
                recordBirth(world, mother, child);
                births++;
            }
        }

        return births;
    }

    private boolean canTryToHaveChild(World world, CharacterEntity character) {
        if (character.getSex() != CharacterSex.FEMALE) {
            return false;
        }

        int age = character.getAgeAtYear(world.getCurrentYear());
        CharacterEntity spouse = character.getSpouse();

        return age >= 18
                && age <= 40
                && spouse != null
                && spouse.isAlive()
                && spouse.getWorldId().equals(character.getWorldId());
    }

    private boolean shouldHaveChild(World world, CharacterEntity mother) {
        CharacterEntity father = mother.getSpouse();
        int averageFertility = (mother.getFertility() + father.getFertility()) / 2;
        double chance = 0.18 * (averageFertility / 100.0) * (mother.getHealth() / 100.0);
        Random random = new Random(world.getRandomSeed()
                ^ (world.getCurrentYear() * 2_000_003L)
                ^ mother.getId()
                ^ father.getId());

        return random.nextDouble() < chance;
    }

    private CharacterEntity createChild(World world, CharacterEntity mother) {
        CharacterEntity father = mother.getSpouse();
        Random random = new Random(world.getRandomSeed()
                ^ (world.getCurrentYear() * 3_000_017L)
                ^ mother.getId()
                ^ father.getId());

        CharacterSex sex = random.nextBoolean() ? CharacterSex.FEMALE : CharacterSex.MALE;
        String firstName = pickName(sex, random);
        int variation = random.nextInt(21) - 10;
        Personality personality = Personality.inheritedFrom(mother.getPersonality(), father.getPersonality(), variation);
        int health = clamp((mother.getHealth() + father.getHealth()) / 2 + variation);
        int fertility = clamp((mother.getFertility() + father.getFertility()) / 2 + variation);

        CharacterEntity child = CharacterEntity.create(
                world,
                mother.getCity(),
                null,
                firstName,
                mother.getLastName(),
                sex,
                "Humano",
                world.getCurrentYear(),
                Math.max(0, mother.getWealth() / 10),
                health,
                fertility,
                personality
        );

        child.assignFamily(mother.getFamily());
        child.updateFamilyLinks(father, mother, null);
        return child;
    }

    private String pickName(CharacterSex sex, Random random) {
        List<String> names = sex == CharacterSex.FEMALE ? FEMALE_NAMES : MALE_NAMES;
        return names.get(random.nextInt(names.size()));
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    private void recordBirth(World world, CharacterEntity mother, CharacterEntity child) {
        eventRecorder.record(
                world,
                child,
                child.getCity(),
                child.getFamily(),
                EventType.CHARACTER_BORN,
                "Personagem nasceu",
                child.getFullName() + " nasceu em " + child.getCityName()
                        + ", filho de " + mother.getSpouse().getFullName()
                        + " e " + mother.getFullName() + ".",
                35,
                EventVisibility.REGIONAL,
                "BirthProcessor"
        );
    }
}
