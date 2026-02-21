package com.dietitianapp.repository;

import com.dietitianapp.domain.Tarif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarifRepository extends JpaRepository<Tarif, Long> {
    List<Tarif> findByKategori(String kategori);
    List<Tarif> findByAdContainingIgnoreCase(String ad);
    List<Tarif> findByZorluk(String zorluk);
}
