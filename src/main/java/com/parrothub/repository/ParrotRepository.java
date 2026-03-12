package com.parrothub.repository;

import com.parrothub.entity.Parrot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParrotRepository extends JpaRepository<Parrot, Long> {
    // Optional: find parrots by species or seller
    List<Parrot> findBySpecies(String species);
    List<Parrot> findBySellerId(Long sellerId);
}
