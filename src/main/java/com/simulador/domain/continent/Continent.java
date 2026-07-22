package com.simulador.domain.continent;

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
@Table(name = "continents")
public class Continent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 30)
    private String discoveryStatus;

    @Column(nullable = false)
    private Double centerLatitude;

    @Column(nullable = false)
    private Double centerLongitude;

    @Column(nullable = false)
    private Double mapScale;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Continent() {
    }

    private Continent(
            World world,
            String name,
            String discoveryStatus,
            Double centerLatitude,
            Double centerLongitude,
            Double mapScale
    ) {
        this.world = world;
        this.name = name;
        this.discoveryStatus = discoveryStatus;
        this.centerLatitude = centerLatitude;
        this.centerLongitude = centerLongitude;
        this.mapScale = mapScale;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Continent create(
            World world,
            String name,
            String discoveryStatus,
            Double centerLatitude,
            Double centerLongitude,
            Double mapScale
    ) {
        return new Continent(world, name, discoveryStatus, centerLatitude, centerLongitude, mapScale);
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

    public String getName() {
        return name;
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

    public Double getMapScale() {
        return mapScale;
    }
}
