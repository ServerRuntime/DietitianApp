package com.dietitianapp.service;

import com.dietitianapp.domain.Besin;
import com.dietitianapp.dto.BesinDTO;
import com.dietitianapp.mapper.BesinMapper;
import com.dietitianapp.repository.BesinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BesinService {

    private final BesinRepository besinRepository;
    private final BesinMapper besinMapper;

    @Transactional(readOnly = true)
    public List<BesinDTO> tumBesinleriGetir() {
        return besinMapper.toDTOList(besinRepository.findAll());
    }

    @Transactional(readOnly = true)
    public BesinDTO besinGetir(Long id) {
        Besin besin = besinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID: " + id + " ile besin bulunamadı"));
        return besinMapper.toDTO(besin);
    }

    @Transactional(readOnly = true)
    public List<BesinDTO> kategoriyeGoreBesinler(String kategori) {
        return besinMapper.toDTOList(besinRepository.findByKategori(kategori));
    }

    @Transactional(readOnly = true)
    public List<BesinDTO> besinAra(String ad) {
        return besinMapper.toDTOList(besinRepository.findByAdContainingIgnoreCase(ad));
    }

    @Transactional
    public BesinDTO besinOlustur(BesinDTO besinDTO) {
        Besin besin = besinMapper.toEntity(besinDTO);
        Besin kaydedilen = besinRepository.save(besin);
        return besinMapper.toDTO(kaydedilen);
    }

    @Transactional
    public BesinDTO besinGuncelle(Long id, BesinDTO besinDTO) {
        Besin besin = besinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID: " + id + " ile besin bulunamadı"));

        besinMapper.updateEntityFromDTO(besin, besinDTO);
        Besin guncellenen = besinRepository.save(besin);
        return besinMapper.toDTO(guncellenen);
    }

    @Transactional
    public void besinSil(Long id) {
        if (!besinRepository.existsById(id)) {
            throw new RuntimeException("ID: " + id + " ile besin bulunamadı");
        }
        besinRepository.deleteById(id);
    }
}
