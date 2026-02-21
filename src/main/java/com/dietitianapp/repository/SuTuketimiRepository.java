package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.SuTuketimi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SuTuketimiRepository extends JpaRepository<SuTuketimi, Long> {
    List<SuTuketimi> findByDanisanAndTarih(Danisan danisan, LocalDate tarih);
    List<SuTuketimi> findByDanisanAndTarihBetween(Danisan danisan, LocalDate baslangic, LocalDate bitis);
    
    @Query("SELECT SUM(s.miktar) FROM SuTuketimi s WHERE s.danisan = :danisan AND s.tarih = :tarih")
    Integer gunlukToplamSuTuketimi(@Param("danisan") Danisan danisan, @Param("tarih") LocalDate tarih);
}
