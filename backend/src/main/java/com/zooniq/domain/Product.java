package com.zooniq.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, length = 20)
    private String species; // DOG, CAT, BOTH

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cloth_style_id", nullable = false)
    private ClothStyle clothStyle;

    @Column(name = "collection_name", nullable = false, length = 120)
    private String collectionName;

    @Column(nullable = false, length = 80)
    private String occasion;

    @Column(name = "closure_type", nullable = false, length = 80)
    private String closureType;

    @Column(name = "base_price_inr", nullable = false)
    private int basePriceInr;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    @Column(name = "is_ethnic", nullable = false)
    private boolean ethnic = false;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<ProductVariant> variants = new ArrayList<>();

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public Brand getBrand() { return brand; }
    public void setBrand(Brand brand) { this.brand = brand; }
    public ClothStyle getClothStyle() { return clothStyle; }
    public void setClothStyle(ClothStyle clothStyle) { this.clothStyle = clothStyle; }
    public String getCollectionName() { return collectionName; }
    public void setCollectionName(String collectionName) { this.collectionName = collectionName; }
    public String getOccasion() { return occasion; }
    public void setOccasion(String occasion) { this.occasion = occasion; }
    public String getClosureType() { return closureType; }
    public void setClosureType(String closureType) { this.closureType = closureType; }
    public int getBasePriceInr() { return basePriceInr; }
    public void setBasePriceInr(int basePriceInr) { this.basePriceInr = basePriceInr; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public boolean isEthnic() { return ethnic; }
    public void setEthnic(boolean ethnic) { this.ethnic = ethnic; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public Instant getCreatedAt() { return createdAt; }
    public List<ProductVariant> getVariants() { return variants; }
}
