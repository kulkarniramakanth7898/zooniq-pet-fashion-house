package com.zooniq.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.util.List;

public class CatalogDtos {
    public record BrandDto(Long id, String name, String slug, String description, boolean active) {}

    public record BrandRequest(
            @NotBlank String name,
            String description
    ) {}

    public record ClothStyleDto(Long id, String name, String slug, String speciesScope, boolean ethnic, String description, boolean active) {}

    public record ClothStyleRequest(
            @NotBlank String name,
            @NotBlank @Pattern(regexp = "DOG|CAT|BOTH") String speciesScope,
            boolean ethnic,
            String description
    ) {}

    public record BreedProfileDto(
            Long id,
            String species,
            String breedName,
            String morphologyCut,
            String defaultSize,
            int neckCmMin,
            int neckCmMax,
            int chestCmMin,
            int chestCmMax,
            int backLengthCmMin,
            int backLengthCmMax,
            String tailorTip
    ) {}

    public record VariantDto(
            Long id,
            String size,
            String color,
            String sku,
            int priceInr,
            int stockQty,
            int lowStockThreshold,
            String stockStatus
    ) {}

    public record VariantRequest(
            Long id,
            @NotBlank String size,
            @NotBlank String color,
            @NotBlank String sku,
            @Min(1) int priceInr,
            @Min(0) int stockQty,
            @Min(1) int lowStockThreshold
    ) {}

    public record ProductDto(
            Long id,
            String name,
            String slug,
            String description,
            String species,
            Long brandId,
            String brandName,
            Long clothStyleId,
            String clothStyleName,
            String collectionName,
            String occasion,
            String closureType,
            int basePriceInr,
            String imageUrl,
            boolean ethnic,
            boolean active,
            List<VariantDto> variants
    ) {}

    public record ProductRequest(
            @NotBlank String name,
            @NotBlank String description,
            @NotBlank @Pattern(regexp = "DOG|CAT|BOTH") String species,
            @Min(1) Long brandId,
            @Min(1) Long clothStyleId,
            @NotBlank String collectionName,
            @NotBlank String occasion,
            @NotBlank String closureType,
            @Min(1) int basePriceInr,
            @NotBlank String imageUrl,
            boolean ethnic,
            @NotEmpty @Valid List<VariantRequest> variants
    ) {}

    public record CatalogFiltersDto(
            List<BrandDto> brands,
            List<ClothStyleDto> clothStyles,
            List<String> collections,
            List<String> occasions,
            List<String> closureTypes,
            List<String> sizes
    ) {}
}
