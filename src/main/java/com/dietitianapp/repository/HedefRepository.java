package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Hedef;
import com.dietitianapp.domain.Hedef.HedefDurumu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HedefRepository extends JpaRepository<Hedef, Long> {
    List<Hedef> findByDanisan(Danisan danisan);
    List<Hedef> findByDanisanAndDurum(Danisan danisan, HedefDurumu durum);
    List<Hedef> findByDurum(HedefDurumu durum);
}
