package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Randevu;
import com.dietitianapp.domain.Randevu.RandevuDurumu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RandevuRepository extends JpaRepository<Randevu, Long> {
    List<Randevu> findByDanisan(Danisan danisan);
    List<Randevu> findByDanisanAndDurum(Danisan danisan, RandevuDurumu durum);
    List<Randevu> findByRandevuTarihiBetween(LocalDateTime baslangic, LocalDateTime bitis);
    List<Randevu> findByDurum(RandevuDurumu durum);
}
