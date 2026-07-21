package com.simulador.domain.event;

import com.simulador.domain.character.CharacterEntity;
import com.simulador.domain.city.City;
import com.simulador.domain.family.Family;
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
@Table(name = "historical_events")
public class HistoricalEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id", nullable = false)
    private World world;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "character_id")
    private CharacterEntity character;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id")
    private City city;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private Family family;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EventType type;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer eventYear;

    @Column(nullable = false)
    private Integer importance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EventVisibility visibility;

    @Column(nullable = false, length = 80)
    private String source;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected HistoricalEvent() {
    }

    private HistoricalEvent(
            World world,
            CharacterEntity character,
            City city,
            Family family,
            EventType type,
            String title,
            String description,
            Integer eventYear,
            Integer importance,
            EventVisibility visibility,
            String source
    ) {
        this.world = world;
        this.character = character;
        this.city = city;
        this.family = family;
        this.type = type;
        this.title = title;
        this.description = description;
        this.eventYear = eventYear;
        this.importance = importance;
        this.visibility = visibility;
        this.source = source;
        this.createdAt = LocalDateTime.now();
    }

    public static HistoricalEvent create(
            World world,
            CharacterEntity character,
            City city,
            Family family,
            EventType type,
            String title,
            String description,
            Integer eventYear,
            Integer importance,
            EventVisibility visibility,
            String source
    ) {
        return new HistoricalEvent(
                world,
                character,
                city,
                family,
                type,
                title,
                description,
                eventYear,
                importance,
                visibility,
                source
        );
    }

    public Long getId() {
        return id;
    }

    public Long getWorldId() {
        return world.getId();
    }

    public Long getCharacterId() {
        return character == null ? null : character.getId();
    }

    public String getCharacterName() {
        return character == null ? null : character.getFullName();
    }

    public Long getCityId() {
        return city == null ? null : city.getId();
    }

    public String getCityName() {
        return city == null ? null : city.getName();
    }

    public Long getFamilyId() {
        return family == null ? null : family.getId();
    }

    public String getFamilyName() {
        return family == null ? null : family.getName();
    }

    public EventType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getEventYear() {
        return eventYear;
    }

    public Integer getImportance() {
        return importance;
    }

    public EventVisibility getVisibility() {
        return visibility;
    }

    public String getSource() {
        return source;
    }
}
