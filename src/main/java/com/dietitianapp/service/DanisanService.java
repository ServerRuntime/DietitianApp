package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.dto.DanisanDTO;
import com.dietitianapp.mapper.DanisanMapper;
import com.dietitianapp.repository.DanisanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DanisanService {

    private final DanisanRepository danisanRepository;
    private final DanisanMapper danisanMapper;

    @Transactional(readOnly = true)
    public List<DanisanDTO> tumDanisanlariGetir() {
        return danisanMapper.toDTOList(danisanRepository.findAll());
    }

    @Transactional(readOnly = true)
    public DanisanDTO danisanGetir(Long id) {
        Danisan danisan = danisanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID: " + id + " ile danışan bulunamadı"));
        return danisanMapper.toDTO(danisan);
    }

    @Transactional(readOnly = true)
    public DanisanDTO emailIleDanisanGetir(String email) {
        Danisan danisan = danisanRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email: " + email + " ile danışan bulunamadı"));
        return danisanMapper.toDTO(danisan);
    }

    @Transactional
    public DanisanDTO danisanOlustur(DanisanDTO danisanDTO) {
        if (danisanRepository.existsByEmail(danisanDTO.getEmail())) {
            throw new RuntimeException("Email " + danisanDTO.getEmail() + " ile danışan zaten mevcut");
        }

        Danisan danisan = danisanMapper.toEntity(danisanDTO);
        Danisan kaydedilen = danisanRepository.save(danisan);
        return danisanMapper.toDTO(kaydedilen);
    }

    @Transactional
    public DanisanDTO danisanGuncelle(Long id, DanisanDTO danisanDTO) {
        Danisan danisan = danisanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID: " + id + " ile danışan bulunamadı"));

        danisanMapper.updateEntityFromDTO(danisan, danisanDTO);
        Danisan guncellenen = danisanRepository.save(danisan);
        return danisanMapper.toDTO(guncellenen);
    }

    @Transactional
    public void danisanSil(Long id) {
        if (!danisanRepository.existsById(id)) {
            throw new RuntimeException("ID: " + id + " ile danışan bulunamadı");
        }
        danisanRepository.deleteById(id);
    }
}
