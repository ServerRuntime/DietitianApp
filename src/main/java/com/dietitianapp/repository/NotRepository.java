package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Not;
import com.dietitianapp.domain.Not.NotTipi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotRepository extends JpaRepository<Not, Long> {
    List<Not> findByDanisan(Danisan danisan);
    List<Not> findByDanisanOrderByTarihDesc(Danisan danisan);
    List<Not> findByDanisanAndTip(Danisan danisan, NotTipi tip);
    List<Not> findByRandevuId(Long randevuId);
}
