package com.simulador.domain.character;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Personality {

    @Column(nullable = false)
    private Integer courage;

    @Column(nullable = false)
    private Integer ambition;

    @Column(nullable = false)
    private Integer empathy;

    @Column(nullable = false)
    private Integer aggressiveness;

    @Column(nullable = false)
    private Integer loyalty;

    @Column(nullable = false)
    private Integer greed;

    @Column(nullable = false)
    private Integer sociability;

    @Column(nullable = false)
    private Integer religiosity;

    @Column(nullable = false)
    private Integer intelligence;

    @Column(nullable = false)
    private Integer discipline;

    protected Personality() {
    }

    public Personality(
            Integer courage,
            Integer ambition,
            Integer empathy,
            Integer aggressiveness,
            Integer loyalty,
            Integer greed,
            Integer sociability,
            Integer religiosity,
            Integer intelligence,
            Integer discipline
    ) {
        this.courage = courage;
        this.ambition = ambition;
        this.empathy = empathy;
        this.aggressiveness = aggressiveness;
        this.loyalty = loyalty;
        this.greed = greed;
        this.sociability = sociability;
        this.religiosity = religiosity;
        this.intelligence = intelligence;
        this.discipline = discipline;
    }

    public static Personality inheritedFrom(Personality firstParent, Personality secondParent, int variation) {
        return new Personality(
                clamp(average(firstParent.courage, secondParent.courage) + variation),
                clamp(average(firstParent.ambition, secondParent.ambition) + variation),
                clamp(average(firstParent.empathy, secondParent.empathy) + variation),
                clamp(average(firstParent.aggressiveness, secondParent.aggressiveness) + variation),
                clamp(average(firstParent.loyalty, secondParent.loyalty) + variation),
                clamp(average(firstParent.greed, secondParent.greed) + variation),
                clamp(average(firstParent.sociability, secondParent.sociability) + variation),
                clamp(average(firstParent.religiosity, secondParent.religiosity) + variation),
                clamp(average(firstParent.intelligence, secondParent.intelligence) + variation),
                clamp(average(firstParent.discipline, secondParent.discipline) + variation)
        );
    }

    private static int average(Integer first, Integer second) {
        return (first + second) / 2;
    }

    private static int clamp(Integer value) {
        return Math.max(0, Math.min(100, value));
    }

    public Integer getCourage() {
        return courage;
    }

    public Integer getAmbition() {
        return ambition;
    }

    public Integer getEmpathy() {
        return empathy;
    }

    public Integer getAggressiveness() {
        return aggressiveness;
    }

    public Integer getLoyalty() {
        return loyalty;
    }

    public Integer getGreed() {
        return greed;
    }

    public Integer getSociability() {
        return sociability;
    }

    public Integer getReligiosity() {
        return religiosity;
    }

    public Integer getIntelligence() {
        return intelligence;
    }

    public Integer getDiscipline() {
        return discipline;
    }
}
