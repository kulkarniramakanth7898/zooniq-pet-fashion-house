package com.zooniq.repository;

import com.zooniq.domain.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    @Query("SELECT v FROM ProductVariant v JOIN FETCH v.product p WHERE p.active = true AND v.stockQty <= v.lowStockThreshold ORDER BY v.stockQty ASC")
    List<ProductVariant> findLowStockVariants();
}
