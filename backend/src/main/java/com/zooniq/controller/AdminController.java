package com.zooniq.controller;

import com.zooniq.dto.CatalogDtos.*;
import com.zooniq.dto.CustomOrderDtos.*;
import com.zooniq.dto.OrderDtos.*;
import com.zooniq.service.CatalogService;
import com.zooniq.service.CustomOrderService;
import com.zooniq.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final CatalogService catalogService;
    private final OrderService orderService;
    private final CustomOrderService customOrderService;

    public AdminController(
            CatalogService catalogService,
            OrderService orderService,
            CustomOrderService customOrderService) {
        this.catalogService = catalogService;
        this.orderService = orderService;
        this.customOrderService = customOrderService;
    }

    @GetMapping("/kpis")
    public AdminKpiDto getKpis() {
        return customOrderService.getAdminKpis();
    }

    // --- Brands ---
    @GetMapping("/brands")
    public List<BrandDto> getBrands() {
        return catalogService.getAllBrands();
    }

    @PostMapping("/brands")
    @ResponseStatus(HttpStatus.CREATED)
    public BrandDto createBrand(@Valid @RequestBody BrandRequest req) {
        return catalogService.createBrand(req);
    }

    @PutMapping("/brands/{id}")
    public BrandDto updateBrand(@PathVariable Long id, @Valid @RequestBody BrandRequest req) {
        return catalogService.updateBrand(id, req);
    }

    @DeleteMapping("/brands/{id}")
    public BrandDto deleteBrand(@PathVariable Long id) {
        return catalogService.deleteOrDeactivateBrand(id);
    }

    // --- Cloth Styles ---
    @GetMapping("/cloth-styles")
    public List<ClothStyleDto> getClothStyles() {
        return catalogService.getAllClothStyles();
    }

    @PostMapping("/cloth-styles")
    @ResponseStatus(HttpStatus.CREATED)
    public ClothStyleDto createClothStyle(@Valid @RequestBody ClothStyleRequest req) {
        return catalogService.createClothStyle(req);
    }

    @PutMapping("/cloth-styles/{id}")
    public ClothStyleDto updateClothStyle(@PathVariable Long id, @Valid @RequestBody ClothStyleRequest req) {
        return catalogService.updateClothStyle(id, req);
    }

    @DeleteMapping("/cloth-styles/{id}")
    public ClothStyleDto deleteClothStyle(@PathVariable Long id) {
        return catalogService.deleteOrDeactivateClothStyle(id);
    }

    // --- Products & Stock ---
    @GetMapping("/products")
    public List<ProductDto> getProducts() {
        return catalogService.getAllProductsAdmin();
    }

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDto createProduct(@Valid @RequestBody ProductRequest req) {
        return catalogService.createProduct(req);
    }

    @PutMapping("/products/{id}")
    public ProductDto updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        return catalogService.updateProduct(id, req);
    }

    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateProduct(@PathVariable Long id) {
        catalogService.deactivateProduct(id);
    }

    @PatchMapping("/variants/{variantId}/stock")
    public VariantDto adjustStock(@PathVariable Long variantId, @RequestParam int delta) {
        return catalogService.adjustVariantStock(variantId, delta);
    }

    // --- Standard Orders ---
    @GetMapping("/orders")
    public List<OrderDto> getOrders() {
        return orderService.getAllOrdersAdmin();
    }

    @PatchMapping("/orders/{id}/status")
    public OrderDto updateOrderStatus(@PathVariable Long id, @Valid @RequestBody UpdateOrderStatusRequest req) {
        return orderService.updateOrderStatus(id, req);
    }

    // --- Custom Stitching Orders ---
    @GetMapping("/custom-orders")
    public List<CustomOrderDto> getCustomOrders() {
        return customOrderService.getAllAdmin();
    }

    @PatchMapping("/custom-orders/{id}")
    public CustomOrderDto updateCustomOrder(@PathVariable Long id, @Valid @RequestBody UpdateCustomOrderRequest req) {
        return customOrderService.updateCustomOrder(id, req);
    }
}
