package com.dietitianapp.repository;

import com.dietitianapp.domain.BeslenmePlani;
import com.dietitianapp.domain.BeslenmePlani.BeslenmePlaniDurumu;
import com.dietitianapp.domain.Danisan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BeslenmePlaniRepository extends JpaRepository<BeslenmePlani, Long> {
    List<BeslenmePlani> findByDanisan(Danisan danisan);
    List<BeslenmePlani> findByDanisanAndDurum(Danisan danisan, BeslenmePlaniDurumu durum);
    List<BeslenmePlani> findByDurum(BeslenmePlaniDurumu durum);
}
