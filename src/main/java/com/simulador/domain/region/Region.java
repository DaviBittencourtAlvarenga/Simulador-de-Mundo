package com.simulador.domain.region;

import com.simulador.domain.continent.Continent;
import com.simulador.domain.world.World;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "regions")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "continent_id", nullable = false)
    private Continent continent;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 60)
    private String terrainType;

    @Column(nullable = false, length = 30)
    private String discoveryStatus;

    @Column(nullable = false)
    private Double centerLatitude;

    @Column(nullable = false)
    private Double centerLongitude;

    @Column(nullable = false)
    private Integer dangerLevel;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Region() {
    }

    private Region(
            World world,
            Continent continent,
            String name,
            String terrainType,
            String discoveryStatus,
            Double centerLatitude,
            Double centerLongitude,
            Integer dangerLevel
    ) {
        this.world = world;
        this.continent = continent;
        this.name = name;
        this.terrainType = terrainType;
        this.discoveryStatus = discoveryStatus;
        this.centerLatitude = centerLatitude;
        this.centerLongitude = centerLongitude;
        this.dangerLevel = dangerLevel;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Region create(
            World world,
            Continent continent,
            String name,
            String terrainType,
            String discoveryStatus,
            Double centerLatitude,
            Double centerLongitude,
            Integer dangerLevel
    ) {
        return new Region(
                world,
                continent,
                name,
                terrainType,
                discoveryStatus,
                centerLatitude,
                centerLongitude,
                dangerLevel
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

    public Long getContinentId() {
        return continent.getId();
    }

    public Continent getContinent() {
        return continent;
    }

    public String getName() {
        return name;
    }

    public String getTerrainType() {
        return terrainType;
    }

    public String getDiscoveryStatus() {
        return discoveryStatus;
    }

    public Double getCenterLatitude() {
        return centerLatitude;
    }

    public Double getCenterLongitude() {
        return centerLongitude;
    }

    public Integer getDangerLevel() {
        return dangerLevel;
    }
}
