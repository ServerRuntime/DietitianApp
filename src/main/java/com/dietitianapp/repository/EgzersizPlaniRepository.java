package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.EgzersizPlani;
import com.dietitianapp.domain.EgzersizPlani.EgzersizPlaniDurumu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EgzersizPlaniRepository extends JpaRepository<EgzersizPlani, Long> {
    List<EgzersizPlani> findByDanisan(Danisan danisan);
    List<EgzersizPlani> findByDanisanAndDurum(Danisan danisan, EgzersizPlaniDurumu durum);
    List<EgzersizPlani> findByDurum(EgzersizPlaniDurumu durum);
}
