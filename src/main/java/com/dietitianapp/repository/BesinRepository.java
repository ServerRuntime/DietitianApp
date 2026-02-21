package com.dietitianapp.repository;

import com.dietitianapp.domain.Besin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BesinRepository extends JpaRepository<Besin, Long> {
    Optional<Besin> findByAd(String ad);
    List<Besin> findByKategori(String kategori);
    List<Besin> findByAdContainingIgnoreCase(String ad);
}
