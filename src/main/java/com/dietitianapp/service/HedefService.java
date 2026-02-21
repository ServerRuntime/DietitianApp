package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Hedef;
import com.dietitianapp.dto.HedefDTO;
import com.dietitianapp.mapper.HedefMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.HedefRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HedefService {

    private final HedefRepository hedefRepository;
    private final DanisanRepository danisanRepository;
    private final HedefMapper hedefMapper;

    @Transactional(readOnly = true)
    public List<HedefDTO> danisanHedefleriGetir(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return hedefMapper.toDTOList(hedefRepository.findByDanisan(danisan));
    }

    @Transactional
    public HedefDTO hedefOlustur(HedefDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        Hedef hedef = hedefMapper.toEntity(dto);
        hedef.setDanisan(danisan);
        
        Hedef kaydedilen = hedefRepository.save(hedef);
        HedefDTO sonuc = hedefMapper.toDTO(kaydedilen);
        sonuc.setIlerlemeYuzdesi(kaydedilen.getIlerlemeYuzdesi());
        return sonuc;
    }

    @Transactional
    public HedefDTO hedefGuncelle(Long id, HedefDTO dto) {
        Hedef hedef = hedefRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hedef bulunamadı: " + id));
        
        hedefMapper.updateEntityFromDTO(hedef, dto);
        Hedef guncellenen = hedefRepository.save(hedef);
        HedefDTO sonuc = hedefMapper.toDTO(guncellenen);
        sonuc.setIlerlemeYuzdesi(guncellenen.getIlerlemeYuzdesi());
        return sonuc;
    }
}
