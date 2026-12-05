package com.zooniq.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "cloth_styles")
public class ClothStyle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String name;

    @Column(nullable = false, unique = true, length = 140)
    private String slug;

    @Column(name = "species_scope", nullable = false, length = 20)
    private String speciesScope; // DOG, CAT, BOTH

    @Column(name = "is_ethnic", nullable = false)
    private boolean ethnic = false;

    @Column(length = 500)
    private String description;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getSpeciesScope() { return speciesScope; }
    public void setSpeciesScope(String speciesScope) { this.speciesScope = speciesScope; }
    public boolean isEthnic() { return ethnic; }
    public void setEthnic(boolean ethnic) { this.ethnic = ethnic; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public Instant getCreatedAt() { return createdAt; }
}
