package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.GunlukBeslenme;
import com.dietitianapp.dto.GunlukBeslenmeDTO;
import com.dietitianapp.mapper.GunlukBeslenmeMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.GunlukBeslenmeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GunlukBeslenmeService {

    private final GunlukBeslenmeRepository gunlukBeslenmeRepository;
    private final DanisanRepository danisanRepository;
    private final GunlukBeslenmeMapper gunlukBeslenmeMapper;

    @Transactional(readOnly = true)
    public List<GunlukBeslenmeDTO> danisanGunlukBeslenmeleriGetir(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return gunlukBeslenmeMapper.toDTOList(gunlukBeslenmeRepository.findByDanisanOrderByTarihDesc(danisan));
    }

    @Transactional(readOnly = true)
    public GunlukBeslenmeDTO gunlukBeslenmeGetir(Long danisanId, LocalDate tarih) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        Optional<GunlukBeslenme> beslenme = gunlukBeslenmeRepository.findByDanisanAndTarih(danisan, tarih);
        return beslenme.map(gunlukBeslenmeMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Bu tarih için beslenme kaydı bulunamadı"));
    }

    @Transactional
    public GunlukBeslenmeDTO gunlukBeslenmeKaydet(GunlukBeslenmeDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        GunlukBeslenme beslenme = gunlukBeslenmeMapper.toEntity(dto);
        beslenme.setDanisan(danisan);
        
        return gunlukBeslenmeMapper.toDTO(gunlukBeslenmeRepository.save(beslenme));
    }
}
