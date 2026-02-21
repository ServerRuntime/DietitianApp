package com.dietitianapp.service;

import com.dietitianapp.domain.Besin;
import com.dietitianapp.domain.Tarif;
import com.dietitianapp.dto.TarifDTO;
import com.dietitianapp.mapper.TarifMapper;
import com.dietitianapp.repository.BesinRepository;
import com.dietitianapp.repository.TarifRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TarifService {

    private final TarifRepository tarifRepository;
    private final BesinRepository besinRepository;
    private final TarifMapper tarifMapper;

    @Transactional(readOnly = true)
    public List<TarifDTO> tumTarifleriGetir() {
        return tarifMapper.toDTOList(tarifRepository.findAll());
    }

    @Transactional(readOnly = true)
    public TarifDTO tarifGetir(Long id) {
        Tarif tarif = tarifRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarif bulunamadı: " + id));
        return tarifMapper.toDTO(tarif);
    }

    @Transactional
    public TarifDTO tarifOlustur(TarifDTO dto) {
        Tarif tarif = tarifMapper.toEntity(dto);
        
        if (dto.getBesinIdleri() != null && !dto.getBesinIdleri().isEmpty()) {
            List<Besin> besinler = dto.getBesinIdleri().stream()
                    .map(besinId -> besinRepository.findById(besinId)
                            .orElseThrow(() -> new RuntimeException("Besin bulunamadı: " + besinId)))
                    .collect(Collectors.toList());
            tarif.setBesinler(besinler);
        }
        
        return tarifMapper.toDTO(tarifRepository.save(tarif));
    }
}
