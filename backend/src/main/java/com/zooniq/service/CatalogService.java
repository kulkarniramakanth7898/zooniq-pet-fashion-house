package com.zooniq.service;

import com.zooniq.domain.*;
import com.zooniq.dto.CatalogDtos.*;
import com.zooniq.exception.BusinessConflictException;
import com.zooniq.exception.ResourceNotFoundException;
import com.zooniq.repository.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class CatalogService {

    private final ProductRepository productRepository;
    private final ProductVariantRepository variantRepository;
    private final BrandRepository brandRepository;
    private final ClothStyleRepository clothStyleRepository;
    private final BreedProfileRepository breedProfileRepository;

    public CatalogService(
            ProductRepository productRepository,
            ProductVariantRepository variantRepository,
            BrandRepository brandRepository,
            ClothStyleRepository clothStyleRepository,
            BreedProfileRepository breedProfileRepository) {
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
        this.brandRepository = brandRepository;
        this.clothStyleRepository = clothStyleRepository;
        this.breedProfileRepository = breedProfileRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductDto> searchProducts(
            String species, Long brandId, Long clothStyleId, String collection,
            String occasion, Integer minPrice, Integer maxPrice, String size,
            String closureType, Boolean ethnicOnly, Boolean inStockOnly, String q) {
        var spec = ProductSpecification.filter(
                species, brandId, clothStyleId, collection, occasion,
                minPrice, maxPrice, size, closureType, ethnicOnly, inStockOnly, q);
        return productRepository.findAll(spec, Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream()
                .map(this::toProductDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductDto getBySlug(String slug) {
        Product p = productRepository.findBySlugAndActiveTrue(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + slug));
        return toProductDto(p);
    }

    @Transactional(readOnly = true)
    public CatalogFiltersDto getFilters() {
        List<Product> activeProducts = productRepository.findAll(
                (root, query, cb) -> cb.isTrue(root.get("active")));
        return new CatalogFiltersDto(
                brandRepository.findByActiveTrueOrderByNameAsc().stream().map(this::toBrandDto).toList(),
                clothStyleRepository.findByActiveTrueOrderByNameAsc().stream().map(this::toClothStyleDto).toList(),
                activeProducts.stream().map(Product::getCollectionName).distinct().sorted().toList(),
                activeProducts.stream().map(Product::getOccasion).distinct().sorted().toList(),
                activeProducts.stream().map(Product::getClosureType).distinct().sorted().toList(),
                List.of("XS", "S", "M", "L", "XL")
        );
    }

    @Transactional(readOnly = true)
    public List<BreedProfileDto> getBreeds(String species) {
        List<BreedProfile> profiles = (species == null || species.isBlank())
                ? breedProfileRepository.findAllByOrderBySpeciesAscBreedNameAsc()
                : breedProfileRepository.findBySpeciesIgnoreCaseOrderByBreedNameAsc(species);
        return profiles.stream().map(b -> new BreedProfileDto(
                b.getId(), b.getSpecies(), b.getBreedName(), b.getMorphologyCut(),
                b.getDefaultSize(), b.getNeckCmMin(), b.getNeckCmMax(),
                b.getChestCmMin(), b.getChestCmMax(), b.getBackLengthCmMin(),
                b.getBackLengthCmMax(), b.getTailorTip()
        )).toList();
    }

    // --- Admin Brand Operations ---
    @Transactional(readOnly = true)
    public List<BrandDto> getAllBrands() {
        return brandRepository.findAll(Sort.by("name")).stream().map(this::toBrandDto).toList();
    }

    @Transactional
    public BrandDto createBrand(BrandRequest req) {
        if (brandRepository.existsByNameIgnoreCase(req.name().trim())) {
            throw new BusinessConflictException("Brand already exists: " + req.name());
        }
        Brand b = new Brand();
        b.setName(req.name().trim());
        b.setSlug(slugify(req.name()));
        b.setDescription(req.description());
        b.setActive(true);
        return toBrandDto(brandRepository.save(b));
    }

    @Transactional
    public BrandDto updateBrand(Long id, BrandRequest req) {
        Brand b = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));
        b.setName(req.name().trim());
        b.setSlug(slugify(req.name()));
        b.setDescription(req.description());
        return toBrandDto(brandRepository.save(b));
    }

    @Transactional
    public BrandDto deleteOrDeactivateBrand(Long id) {
        Brand b = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));
        if (productRepository.existsByBrandId(id)) {
            b.setActive(false);
            return toBrandDto(brandRepository.save(b));
        }
        brandRepository.delete(b);
        return new BrandDto(b.getId(), b.getName(), b.getSlug(), b.getDescription(), false);
    }

    // --- Admin Cloth Style Operations ---
    @Transactional(readOnly = true)
    public List<ClothStyleDto> getAllClothStyles() {
        return clothStyleRepository.findAll(Sort.by("name")).stream().map(this::toClothStyleDto).toList();
    }

    @Transactional
    public ClothStyleDto createClothStyle(ClothStyleRequest req) {
        if (clothStyleRepository.existsByNameIgnoreCase(req.name().trim())) {
            throw new BusinessConflictException("Cloth style already exists: " + req.name());
        }
        ClothStyle cs = new ClothStyle();
        cs.setName(req.name().trim());
        cs.setSlug(slugify(req.name()));
        cs.setSpeciesScope(req.speciesScope().toUpperCase());
        cs.setEthnic(req.ethnic());
        cs.setDescription(req.description());
        cs.setActive(true);
        return toClothStyleDto(clothStyleRepository.save(cs));
    }

    @Transactional
    public ClothStyleDto updateClothStyle(Long id, ClothStyleRequest req) {
        ClothStyle cs = clothStyleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cloth style not found"));
        cs.setName(req.name().trim());
        cs.setSlug(slugify(req.name()));
        cs.setSpeciesScope(req.speciesScope().toUpperCase());
        cs.setEthnic(req.ethnic());
        cs.setDescription(req.description());
        return toClothStyleDto(clothStyleRepository.save(cs));
    }

    @Transactional
    public ClothStyleDto deleteOrDeactivateClothStyle(Long id) {
        ClothStyle cs = clothStyleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cloth style not found"));
        if (productRepository.existsByClothStyleId(id)) {
            cs.setActive(false);
            return toClothStyleDto(clothStyleRepository.save(cs));
        }
        clothStyleRepository.delete(cs);
        return new ClothStyleDto(cs.getId(), cs.getName(), cs.getSlug(), cs.getSpeciesScope(), cs.isEthnic(), cs.getDescription(), false);
    }

    // --- Admin Product & Variant Operations ---
    @Transactional(readOnly = true)
    public List<ProductDto> getAllProductsAdmin() {
        return productRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream().map(this::toProductDto).toList();
    }

    @Transactional
    public ProductDto createProduct(ProductRequest req) {
        Brand brand = brandRepository.findById(req.brandId())
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));
        ClothStyle style = clothStyleRepository.findById(req.clothStyleId())
                .orElseThrow(() -> new ResourceNotFoundException("Cloth style not found"));

        Product p = new Product();
        applyProductFields(p, req, brand, style);
        p.setSlug(slugify(req.name()) + "-" + System.currentTimeMillis() % 10000);
        p.setActive(true);

        for (VariantRequest vr : req.variants()) {
            ProductVariant v = new ProductVariant();
            v.setProduct(p);
            v.setSize(vr.size().toUpperCase());
            v.setColor(vr.color().trim());
            v.setSku(vr.sku().trim().toUpperCase());
            v.setPriceInr(vr.priceInr());
            v.setStockQty(vr.stockQty());
            v.setLowStockThreshold(vr.lowStockThreshold());
            p.getVariants().add(v);
        }
        return toProductDto(productRepository.save(p));
    }

    @Transactional
    public ProductDto updateProduct(Long id, ProductRequest req) {
        Product p = productRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        Brand brand = brandRepository.findById(req.brandId())
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));
        ClothStyle style = clothStyleRepository.findById(req.clothStyleId())
                .orElseThrow(() -> new ResourceNotFoundException("Cloth style not found"));

        applyProductFields(p, req, brand, style);
        p.getVariants().clear();
        for (VariantRequest vr : req.variants()) {
            ProductVariant v = new ProductVariant();
            v.setProduct(p);
            v.setSize(vr.size().toUpperCase());
            v.setColor(vr.color().trim());
            v.setSku(vr.sku().trim().toUpperCase());
            v.setPriceInr(vr.priceInr());
            v.setStockQty(vr.stockQty());
            v.setLowStockThreshold(vr.lowStockThreshold());
            p.getVariants().add(v);
        }
        return toProductDto(productRepository.save(p));
    }

    @Transactional
    public void deactivateProduct(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        p.setActive(false);
        productRepository.save(p);
    }

    @Transactional
    public VariantDto adjustVariantStock(Long variantId, int delta) {
        ProductVariant v = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found"));
        int next = v.getStockQty() + delta;
        if (next < 0) {
            throw new BusinessConflictException("Stock cannot be negative.");
        }
        v.setStockQty(next);
        return toVariantDto(variantRepository.save(v));
    }

    private void applyProductFields(Product p, ProductRequest req, Brand brand, ClothStyle style) {
        p.setName(req.name().trim());
        p.setDescription(req.description().trim());
        p.setSpecies(req.species().toUpperCase());
        p.setBrand(brand);
        p.setClothStyle(style);
        p.setCollectionName(req.collectionName().trim());
        p.setOccasion(req.occasion().trim());
        p.setClosureType(req.closureType().trim());
        p.setBasePriceInr(req.basePriceInr());
        p.setImageUrl(req.imageUrl().trim());
        p.setEthnic(req.ethnic());
    }

    public ProductDto toProductDto(Product p) {
        return new ProductDto(
                p.getId(), p.getName(), p.getSlug(), p.getDescription(), p.getSpecies(),
                p.getBrand().getId(), p.getBrand().getName(),
                p.getClothStyle().getId(), p.getClothStyle().getName(),
                p.getCollectionName(), p.getOccasion(), p.getClosureType(),
                p.getBasePriceInr(), p.getImageUrl(), p.isEthnic(), p.isActive(),
                p.getVariants().stream().map(this::toVariantDto).toList()
        );
    }

    public VariantDto toVariantDto(ProductVariant v) {
        String status;
        if (v.getStockQty() <= 0) {
            status = "OUT_OF_STOCK";
        } else if (v.getStockQty() <= v.getLowStockThreshold()) {
            status = "LOW_STOCK";
        } else {
            status = "IN_STOCK";
        }
        return new VariantDto(
                v.getId(), v.getSize(), v.getColor(), v.getSku(),
                v.getPriceInr(), v.getStockQty(), v.getLowStockThreshold(), status
        );
    }

    public BrandDto toBrandDto(Brand b) {
        return new BrandDto(b.getId(), b.getName(), b.getSlug(), b.getDescription(), b.isActive());
    }

    public ClothStyleDto toClothStyleDto(ClothStyle cs) {
        return new ClothStyleDto(cs.getId(), cs.getName(), cs.getSlug(), cs.getSpeciesScope(), cs.isEthnic(), cs.getDescription(), cs.isActive());
    }

    private String slugify(String input) {
        return input.trim().toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
