package com.simulador.domain.character;

import com.simulador.domain.city.City;
import com.simulador.domain.family.Family;
import com.simulador.domain.profession.Profession;
import com.simulador.domain.world.World;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "characters")
public class CharacterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profession_id")
    private Profession profession;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private Family family;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "father_id")
    private CharacterEntity father;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mother_id")
    private CharacterEntity mother;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spouse_id")
    private CharacterEntity spouse;

    @Column(nullable = false, length = 80)
    private String firstName;

    @Column(nullable = false, length = 80)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CharacterSex sex;

    @Column(nullable = false, length = 40)
    private String species;

    @Column(nullable = false)
    private Integer birthYear;

    private Integer deathYear;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private LifeStatus lifeStatus;

    @Column(nullable = false)
    private Integer wealth;

    @Column(nullable = false)
    private Integer health;

    @Column(nullable = false)
    private Integer fertility;

    @Embedded
    private Personality personality;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected CharacterEntity() {
    }

    private CharacterEntity(
            World world,
            City city,
            Profession profession,
            String firstName,
            String lastName,
            CharacterSex sex,
            String species,
            Integer birthYear,
            Integer wealth,
            Integer health,
            Integer fertility,
            Personality personality
    ) {
        this.world = world;
        this.city = city;
        this.profession = profession;
        this.firstName = firstName;
        this.lastName = lastName;
        this.sex = sex;
        this.species = species;
        this.birthYear = birthYear;
        this.lifeStatus = LifeStatus.ALIVE;
        this.wealth = wealth;
        this.health = health;
        this.fertility = fertility;
        this.personality = personality;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static CharacterEntity create(
            World world,
            City city,
            Profession profession,
            String firstName,
            String lastName,
            CharacterSex sex,
            String species,
            Integer birthYear,
            Integer wealth,
            Integer health,
            Integer fertility,
            Personality personality
    ) {
        return new CharacterEntity(
                world,
                city,
                profession,
                firstName,
                lastName,
                sex,
                species,
                birthYear,
                wealth,
                health,
                fertility,
                personality
        );
    }

    public Long getId() {
        return id;
    }

    public Long getWorldId() {
        return world.getId();
    }

    public World getWorld() {
        return world;
    }

    public Integer getWorldCurrentYear() {
        return world.getCurrentYear();
    }

    public Long getCityId() {
        return city.getId();
    }

    public City getCity() {
        return city;
    }

    public String getCityName() {
        return city.getName();
    }

    public Long getProfessionId() {
        return profession == null ? null : profession.getId();
    }

    public String getProfessionName() {
        return profession == null ? null : profession.getName();
    }

    public Long getFamilyId() {
        return family == null ? null : family.getId();
    }

    public String getFamilyName() {
        return family == null ? null : family.getName();
    }

    public Family getFamily() {
        return family;
    }

    public Long getFatherId() {
        return father == null ? null : father.getId();
    }

    public CharacterEntity getFather() {
        return father;
    }

    public String getFatherName() {
        return father == null ? null : father.getFullName();
    }

    public Long getMotherId() {
        return mother == null ? null : mother.getId();
    }

    public CharacterEntity getMother() {
        return mother;
    }

    public String getMotherName() {
        return mother == null ? null : mother.getFullName();
    }

    public Long getSpouseId() {
        return spouse == null ? null : spouse.getId();
    }

    public CharacterEntity getSpouse() {
        return spouse;
    }

    public String getSpouseName() {
        return spouse == null ? null : spouse.getFullName();
    }

    public void updateFamilyLinks(CharacterEntity father, CharacterEntity mother, CharacterEntity spouse) {
        this.father = father;
        this.mother = mother;
        this.spouse = spouse;
        this.updatedAt = LocalDateTime.now();
    }

    public void assignFamily(Family family) {
        this.family = family;
        this.updatedAt = LocalDateTime.now();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public CharacterSex getSex() {
        return sex;
    }

    public String getSpecies() {
        return species;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public LifeStatus getLifeStatus() {
        return lifeStatus;
    }

    public boolean isAlive() {
        return lifeStatus == LifeStatus.ALIVE;
    }

    public Integer getAgeAtYear(Integer year) {
        return year - birthYear;
    }

    public void die(Integer year) {
        this.lifeStatus = LifeStatus.DEAD;
        this.deathYear = year;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getWealth() {
        return wealth;
    }

    public Integer getHealth() {
        return health;
    }

    public Integer getFertility() {
        return fertility;
    }

    public Personality getPersonality() {
        return personality;
    }
}
