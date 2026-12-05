package com.zooniq.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "breed_profiles")
public class BreedProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String species; // DOG, CAT

    @Column(name = "breed_name", nullable = false, unique = true, length = 120)
    private String breedName;

    @Column(name = "morphology_cut", nullable = false, length = 40)
    private String morphologyCut; // BARREL, LONG_BACK, DEEP_CHEST, TOY, FELINE_AGILE

    @Column(name = "default_size", nullable = false, length = 10)
    private String defaultSize;

    @Column(name = "neck_cm_min", nullable = false)
    private int neckCmMin;

    @Column(name = "neck_cm_max", nullable = false)
    private int neckCmMax;

    @Column(name = "chest_cm_min", nullable = false)
    private int chestCmMin;

    @Column(name = "chest_cm_max", nullable = false)
    private int chestCmMax;

    @Column(name = "back_length_cm_min", nullable = false)
    private int backLengthCmMin;

    @Column(name = "back_length_cm_max", nullable = false)
    private int backLengthCmMax;

    @Column(name = "tailor_tip", nullable = false, length = 500)
    private String tailorTip;

    public Long getId() { return id; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getBreedName() { return breedName; }
    public void setBreedName(String breedName) { this.breedName = breedName; }
    public String getMorphologyCut() { return morphologyCut; }
    public void setMorphologyCut(String morphologyCut) { this.morphologyCut = morphologyCut; }
    public String getDefaultSize() { return defaultSize; }
    public void setDefaultSize(String defaultSize) { this.defaultSize = defaultSize; }
    public int getNeckCmMin() { return neckCmMin; }
    public void setNeckCmMin(int neckCmMin) { this.neckCmMin = neckCmMin; }
    public int getNeckCmMax() { return neckCmMax; }
    public void setNeckCmMax(int neckCmMax) { this.neckCmMax = neckCmMax; }
    public int getChestCmMin() { return chestCmMin; }
    public void setChestCmMin(int chestCmMin) { this.chestCmMin = chestCmMin; }
    public int getChestCmMax() { return chestCmMax; }
    public void setChestCmMax(int chestCmMax) { this.chestCmMax = chestCmMax; }
    public int getBackLengthCmMin() { return backLengthCmMin; }
    public void setBackLengthCmMin(int backLengthCmMin) { this.backLengthCmMin = backLengthCmMin; }
    public int getBackLengthCmMax() { return backLengthCmMax; }
    public void setBackLengthCmMax(int backLengthCmMax) { this.backLengthCmMax = backLengthCmMax; }
    public String getTailorTip() { return tailorTip; }
    public void setTailorTip(String tailorTip) { this.tailorTip = tailorTip; }
}
