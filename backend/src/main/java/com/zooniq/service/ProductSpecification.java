package com.zooniq.service;

import com.zooniq.domain.Product;
import com.zooniq.domain.ProductVariant;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class ProductSpecification {

    private ProductSpecification() {}

    public static Specification<Product> filter(
            String species,
            Long brandId,
            Long clothStyleId,
            String collection,
            String occasion,
            Integer minPrice,
            Integer maxPrice,
            String size,
            String closureType,
            Boolean ethnicOnly,
            Boolean inStockOnly,
            String q) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.isTrue(root.get("active")));

            if (species != null && !species.isBlank() && !"ALL".equalsIgnoreCase(species)) {
                predicates.add(cb.or(
                        cb.equal(cb.upper(root.get("species")), species.toUpperCase()),
                        cb.equal(cb.upper(root.get("species")), "BOTH")
                ));
            }
            if (brandId != null) {
                predicates.add(cb.equal(root.get("brand").get("id"), brandId));
            }
            if (clothStyleId != null) {
                predicates.add(cb.equal(root.get("clothStyle").get("id"), clothStyleId));
            }
            if (collection != null && !collection.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("collectionName")), collection.toLowerCase()));
            }
            if (occasion != null && !occasion.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("occasion")), occasion.toLowerCase()));
            }
            if (closureType != null && !closureType.isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("closureType")), closureType.toLowerCase()));
            }
            if (Boolean.TRUE.equals(ethnicOnly)) {
                predicates.add(cb.isTrue(root.get("ethnic")));
            }
            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("basePriceInr"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("basePriceInr"), maxPrice));
            }
            if (q != null && !q.isBlank()) {
                String pattern = "%" + q.trim().toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("name")), pattern),
                        cb.like(cb.lower(root.get("description")), pattern),
                        cb.like(cb.lower(root.get("occasion")), pattern),
                        cb.like(cb.lower(root.get("collectionName")), pattern)
                ));
            }

            if ((size != null && !size.isBlank()) || Boolean.TRUE.equals(inStockOnly)) {
                query.distinct(true);
                Join<Product, ProductVariant> variantJoin = root.join("variants", JoinType.INNER);
                if (size != null && !size.isBlank()) {
                    predicates.add(cb.equal(cb.upper(variantJoin.get("size")), size.toUpperCase()));
                }
                if (Boolean.TRUE.equals(inStockOnly)) {
                    predicates.add(cb.greaterThan(variantJoin.get("stockQty"), 0));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
