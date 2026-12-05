package com.zooniq.repository;

import com.zooniq.domain.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, Long> {
    List<Brand> findByActiveTrueOrderByNameAsc();
    Optional<Brand> findBySlug(String slug);
    boolean existsByNameIgnoreCase(String name);
}
