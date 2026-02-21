package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.SuTuketimi;
import com.dietitianapp.dto.SuTuketimiDTO;
import com.dietitianapp.mapper.SuTuketimiMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.SuTuketimiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SuTuketimiService {

    private final SuTuketimiRepository suTuketimiRepository;
    private final DanisanRepository danisanRepository;
    private final SuTuketimiMapper suTuketimiMapper;

    @Transactional(readOnly = true)
    public List<SuTuketimiDTO> gunlukSuTuketimiGetir(Long danisanId, LocalDate tarih) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return suTuketimiMapper.toDTOList(suTuketimiRepository.findByDanisanAndTarih(danisan, tarih));
    }

    @Transactional(readOnly = true)
    public Integer gunlukToplamSuTuketimi(Long danisanId, LocalDate tarih) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        Integer toplam = suTuketimiRepository.gunlukToplamSuTuketimi(danisan, tarih);
        return toplam != null ? toplam : 0;
    }

    @Transactional
    public SuTuketimiDTO suTuketimiKaydet(SuTuketimiDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        SuTuketimi suTuketimi = suTuketimiMapper.toEntity(dto);
        suTuketimi.setDanisan(danisan);
        
        return suTuketimiMapper.toDTO(suTuketimiRepository.save(suTuketimi));
    }
}
