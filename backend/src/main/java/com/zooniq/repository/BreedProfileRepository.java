package com.zooniq.repository;

import com.zooniq.domain.BreedProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BreedProfileRepository extends JpaRepository<BreedProfile, Long> {
    List<BreedProfile> findBySpeciesIgnoreCaseOrderByBreedNameAsc(String species);
    List<BreedProfile> findAllByOrderBySpeciesAscBreedNameAsc();
}
