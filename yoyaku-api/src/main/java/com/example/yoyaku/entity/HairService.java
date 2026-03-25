package com.example.yoyaku.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class HairService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer durationMin;
    private Integer price;

    public HairService() {}

    public HairService(Long id, String name, Integer durationMin, Integer price) {
        this.id = id;
        this.name = name;
        this.durationMin = durationMin;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getDurationMin() { return durationMin; }
    public void setDurationMin(Integer durationMin) { this.durationMin = durationMin; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
}
