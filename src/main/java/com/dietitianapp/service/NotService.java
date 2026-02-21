package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Not;
import com.dietitianapp.dto.NotDTO;
import com.dietitianapp.mapper.NotMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.NotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotService {

    private final NotRepository notRepository;
    private final DanisanRepository danisanRepository;
    private final NotMapper notMapper;

    @Transactional(readOnly = true)
    public List<NotDTO> danisanNotlariGetir(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return notMapper.toDTOList(notRepository.findByDanisanOrderByTarihDesc(danisan));
    }

    @Transactional
    public NotDTO notOlustur(NotDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        Not not = notMapper.toEntity(dto);
        not.setDanisan(danisan);
        
        return notMapper.toDTO(notRepository.save(not));
    }

    @Transactional
    public void notSil(Long id) {
        notRepository.deleteById(id);
    }
}
