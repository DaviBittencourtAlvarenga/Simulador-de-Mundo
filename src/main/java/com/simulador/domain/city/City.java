package com.simulador.domain.city;

import com.simulador.domain.region.Region;
import com.simulador.domain.world.World;
import jakarta.persistence.Column;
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
@Table(name = "cities")
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 120)
    private String region;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id")
    private Region mapRegion;

    @Column(nullable = false)
    private Integer foundingYear;

    @Column(nullable = false)
    private Integer population;

    @Column(nullable = false)
    private Integer wealth;

    @Column(nullable = false)
    private Integer security;

    @Column(nullable = false)
    private Integer availableFood;

    @Column(nullable = false)
    private Integer populationCapacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CityStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected City() {
    }

    private City(
            World world,
            Region mapRegion,
            String name,
            String region,
            Integer foundingYear,
            Integer population,
            Integer wealth,
            Integer security,
            Integer availableFood,
            Integer populationCapacity
    ) {
        this.world = world;
        this.mapRegion = mapRegion;
        this.name = name;
        this.region = region;
        this.foundingYear = foundingYear;
        this.population = population;
        this.wealth = wealth;
        this.security = security;
        this.availableFood = availableFood;
        this.populationCapacity = populationCapacity;
        this.status = CityStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static City create(
            World world,
            Region mapRegion,
            String name,
            String region,
            Integer foundingYear,
            Integer population,
            Integer wealth,
            Integer security,
            Integer availableFood,
            Integer populationCapacity
    ) {
        return new City(
                world,
                mapRegion,
                name,
                region,
                foundingYear,
                population,
                wealth,
                security,
                availableFood,
                populationCapacity
        );
    }

    public Long getId() {
        return id;
    }

    public Long getWorldId() {
        return world.getId();
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public Long getRegionId() {
        return mapRegion == null ? null : mapRegion.getId();
    }

    public Integer getFoundingYear() {
        return foundingYear;
    }

    public Integer getPopulation() {
        return population;
    }

    public Integer getWealth() {
        return wealth;
    }

    public Integer getSecurity() {
        return security;
    }

    public Integer getAvailableFood() {
        return availableFood;
    }

    public Integer getPopulationCapacity() {
        return populationCapacity;
    }

    public CityStatus getStatus() {
        return status;
    }
}
