package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.GunlukBeslenme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GunlukBeslenmeRepository extends JpaRepository<GunlukBeslenme, Long> {
    List<GunlukBeslenme> findByDanisan(Danisan danisan);
    List<GunlukBeslenme> findByDanisanOrderByTarihDesc(Danisan danisan);
    Optional<GunlukBeslenme> findByDanisanAndTarih(Danisan danisan, LocalDate tarih);
    List<GunlukBeslenme> findByDanisanAndTarihBetween(Danisan danisan, LocalDate baslangic, LocalDate bitis);
}
