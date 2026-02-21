package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Foto;
import com.dietitianapp.dto.FotoDTO;
import com.dietitianapp.mapper.FotoMapper;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.FotoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FotoService {

    private final FotoRepository fotoRepository;
    private final DanisanRepository danisanRepository;
    private final FotoMapper fotoMapper;

    @Transactional(readOnly = true)
    public List<FotoDTO> danisanFotolariGetir(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));
        return fotoMapper.toDTOList(fotoRepository.findByDanisanOrderByCekimTarihiDesc(danisan));
    }

    @Transactional
    public FotoDTO fotoKaydet(FotoDTO dto) {
        Danisan danisan = danisanRepository.findById(dto.getDanisanId())
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + dto.getDanisanId()));
        
        Foto foto = fotoMapper.toEntity(dto);
        foto.setDanisan(danisan);
        
        return fotoMapper.toDTO(fotoRepository.save(foto));
    }

    @Transactional
    public void fotoSil(Long id) {
        fotoRepository.deleteById(id);
    }
}
