package com.zooniq.repository;

import com.zooniq.domain.ClothStyle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClothStyleRepository extends JpaRepository<ClothStyle, Long> {
    List<ClothStyle> findByActiveTrueOrderByNameAsc();
    Optional<ClothStyle> findBySlug(String slug);
    boolean existsByNameIgnoreCase(String name);
}
