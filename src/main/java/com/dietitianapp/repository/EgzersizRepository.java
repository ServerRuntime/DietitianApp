package com.dietitianapp.repository;

import com.dietitianapp.domain.Egzersiz;
import com.dietitianapp.domain.Egzersiz.EgzersizTipi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EgzersizRepository extends JpaRepository<Egzersiz, Long> {
    List<Egzersiz> findByTip(EgzersizTipi tip);
    List<Egzersiz> findByKasGrubu(String kasGrubu);
    List<Egzersiz> findByAdContainingIgnoreCase(String ad);
    List<Egzersiz> findByKategori(String kategori);
}
