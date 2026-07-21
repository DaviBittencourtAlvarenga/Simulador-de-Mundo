package com.simulador.domain.profession;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "professions")
public class Profession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;

    @Column(nullable = false, length = 60)
    private String category;

    @Column(nullable = false)
    private Integer averageIncome;

    @Column(nullable = false)
    private Integer minimumAge;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Profession() {
    }

    private Profession(String name, String category, Integer averageIncome, Integer minimumAge) {
        this.name = name;
        this.category = category;
        this.averageIncome = averageIncome;
        this.minimumAge = minimumAge;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static Profession create(String name, String category, Integer averageIncome, Integer minimumAge) {
        return new Profession(name, category, averageIncome, minimumAge);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public Integer getAverageIncome() {
        return averageIncome;
    }

    public Integer getMinimumAge() {
        return minimumAge;
    }
}
