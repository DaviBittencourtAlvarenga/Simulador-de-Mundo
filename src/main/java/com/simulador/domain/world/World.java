package com.simulador.domain.world;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "worlds")
public class World {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false)
    private Integer currentYear;

    @Column(nullable = false)
    private LocalDate currentDate;

    @Column(nullable = false)
    private Long randomSeed;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private WorldStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected World() {
    }

    private World(String name, Integer currentYear, Long randomSeed) {
        this.name = name;
        this.currentYear = currentYear;
        this.currentDate = LocalDate.of(currentYear, 1, 1);
        this.randomSeed = randomSeed;
        this.status = WorldStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static World create(String name, Integer initialYear, Long randomSeed) {
        return new World(name, initialYear, randomSeed);
    }

    public void advanceYears(Integer years) {
        this.currentYear = this.currentYear + years;
        this.currentDate = LocalDate.of(this.currentYear, 1, 1);
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getCurrentYear() {
        return currentYear;
    }

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public Long getRandomSeed() {
        return randomSeed;
    }

    public WorldStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
