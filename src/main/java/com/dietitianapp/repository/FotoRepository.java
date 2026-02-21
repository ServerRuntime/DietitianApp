package com.dietitianapp.repository;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Foto;
import com.dietitianapp.domain.Foto.FotoTipi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FotoRepository extends JpaRepository<Foto, Long> {
    List<Foto> findByDanisan(Danisan danisan);
    List<Foto> findByDanisanOrderByCekimTarihiDesc(Danisan danisan);
    List<Foto> findByDanisanAndTip(Danisan danisan, FotoTipi tip);
}
