package com.simulador.domain.family;

import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.city.City;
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
@Table(name = "families")
public class Family {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "founder_id")
    private CharacterEntity founder;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "origin_city_id", nullable = false)
    private City originCity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "current_city_id", nullable = false)
    private City currentCity;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false)
    private Integer wealth;

    @Column(nullable = false)
    private Integer reputation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private FamilyStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Family() {
    }

    private Family(
            World world,
            CharacterEntity founder,
            City originCity,
            City currentCity,
            String name,
            Integer wealth,
            Integer reputation
    ) {
        this.world = world;
        this.founder = founder;
        this.originCity = originCity;
        this.currentCity = currentCity;
        this.name = name;
        this.wealth = wealth;
        this.reputation = reputation;
        this.status = FamilyStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Family create(
            World world,
            CharacterEntity founder,
            City originCity,
            City currentCity,
            String name,
            Integer wealth,
            Integer reputation
    ) {
        return new Family(world, founder, originCity, currentCity, name, wealth, reputation);
    }

    public Long getId() {
        return id;
    }

    public Long getWorldId() {
        return world.getId();
    }

    public Long getFounderId() {
        return founder == null ? null : founder.getId();
    }

    public String getFounderName() {
        return founder == null ? null : founder.getFullName();
    }

    public Long getOriginCityId() {
        return originCity.getId();
    }

    public String getOriginCityName() {
        return originCity.getName();
    }

    public Long getCurrentCityId() {
        return currentCity.getId();
    }

    public String getCurrentCityName() {
        return currentCity.getName();
    }

    public String getName() {
        return name;
    }

    public Integer getWealth() {
        return wealth;
    }

    public Integer getReputation() {
        return reputation;
    }

    public FamilyStatus getStatus() {
        return status;
    }
}
