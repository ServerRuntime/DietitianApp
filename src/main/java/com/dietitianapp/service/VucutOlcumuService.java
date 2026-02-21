package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.VucutOlcumu;
import com.dietitianapp.dto.VucutOlcumuDTO;
import com.dietitianapp.mapper.VucutOlcumuMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.VucutOlcumuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VucutOlcumuService {

    private final VucutOlcumuRepository vucutOlcumuRepository;
    private final DanisanRepository danisanRepository;
    private final VucutOlcumuMapper vucutOlcumuMapper;

    @Transactional(readOnly = true)
    public List<VucutOlcumuDTO> danisanOlcumleriGetir(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return vucutOlcumuMapper.toDTOList(vucutOlcumuRepository.findByDanisanOrderByOlcumTarihiDesc(danisan));
    }

    @Transactional
    public VucutOlcumuDTO olcumKaydet(VucutOlcumuDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        VucutOlcumu olcum = vucutOlcumuMapper.toEntity(dto);
        olcum.setDanisan(danisan);
        
        VucutOlcumu kaydedilen = vucutOlcumuRepository.save(olcum);
        VucutOlcumuDTO sonuc = vucutOlcumuMapper.toDTO(kaydedilen);
        sonuc.setBmi(kaydedilen.getBMI());
        sonuc.setBelKalcaOrani(kaydedilen.getBelKalcaOrani());
        return sonuc;
    }

    @Transactional
    public void olcumSil(Long id) {
        vucutOlcumuRepository.deleteById(id);
    }
}
