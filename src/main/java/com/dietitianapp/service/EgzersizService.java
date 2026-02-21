package com.dietitianapp.service;

import com.dietitianapp.domain.Egzersiz;
import com.dietitianapp.dto.EgzersizDTO;
import com.dietitianapp.mapper.EgzersizMapper;
import com.dietitianapp.repository.EgzersizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EgzersizService {

    private final EgzersizRepository egzersizRepository;
    private final EgzersizMapper egzersizMapper;

    @Transactional(readOnly = true)
    public List<EgzersizDTO> tumEgzersizleriGetir() {
        return egzersizMapper.toDTOList(egzersizRepository.findAll());
    }

    @Transactional(readOnly = true)
    public EgzersizDTO egzersizGetir(Long id) {
        Egzersiz egzersiz = egzersizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Egzersiz bulunamadı: " + id));
        return egzersizMapper.toDTO(egzersiz);
    }

    @Transactional
    public EgzersizDTO egzersizOlustur(EgzersizDTO dto) {
        Egzersiz egzersiz = egzersizMapper.toEntity(dto);
        return egzersizMapper.toDTO(egzersizRepository.save(egzersiz));
    }
}
