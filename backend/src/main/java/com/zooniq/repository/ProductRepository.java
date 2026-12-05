package com.zooniq.repository;

import com.zooniq.domain.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    @EntityGraph(attributePaths = {"brand", "clothStyle", "variants"})
    Optional<Product> findBySlugAndActiveTrue(String slug);

    @EntityGraph(attributePaths = {"brand", "clothStyle", "variants"})
    Optional<Product> findWithDetailsById(Long id);

    boolean existsByBrandId(Long brandId);
    boolean existsByClothStyleId(Long clothStyleId);
}
