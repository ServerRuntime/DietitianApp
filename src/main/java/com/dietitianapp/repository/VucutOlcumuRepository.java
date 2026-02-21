package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.VucutOlcumu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VucutOlcumuRepository extends JpaRepository<VucutOlcumu, Long> {
    List<VucutOlcumu> findByDanisan(Danisan danisan);
    List<VucutOlcumu> findByDanisanOrderByOlcumTarihiDesc(Danisan danisan);
    List<VucutOlcumu> findByDanisanAndOlcumTarihiBetween(Danisan danisan, LocalDate baslangic, LocalDate bitis);
}
