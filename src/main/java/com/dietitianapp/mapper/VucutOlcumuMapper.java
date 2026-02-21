package com.dietitianapp.mapper;

import com.dietitianapp.domain.VucutOlcumu;
import com.dietitianapp.dto.VucutOlcumuDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class VucutOlcumuMapper extends AbstractEntityMapper<VucutOlcumu, VucutOlcumuDTO> {

    @Override
    public VucutOlcumuDTO toDTO(VucutOlcumu entity) {
        if (entity == null) return null;
        
        VucutOlcumuDTO dto = new VucutOlcumuDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setOlcumTarihi(entity.getOlcumTarihi());
        dto.setKilo(entity.getKilo());
        dto.setBoy(entity.getBoy());
        dto.setVucutYagOrani(entity.getVucutYagOrani());
        dto.setKasKutlesi(entity.getKasKutlesi());
        dto.setBelCevresi(entity.getBelCevresi());
        dto.setKalcaCevresi(entity.getKalcaCevresi());
        dto.setGogusCevresi(entity.getGogusCevresi());
        dto.setKolCevresi(entity.getKolCevresi());
        dto.setUylukCevresi(entity.getUylukCevresi());
        dto.setNotlar(entity.getNotlar());
        dto.setBmi(entity.getBMI());
        dto.setBelKalcaOrani(entity.getBelKalcaOrani());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public VucutOlcumu toEntity(VucutOlcumuDTO dto) {
        if (dto == null) return null;
        
        VucutOlcumu entity = new VucutOlcumu();
        entity.setOlcumTarihi(dto.getOlcumTarihi());
        entity.setKilo(dto.getKilo());
        entity.setBoy(dto.getBoy());
        entity.setVucutYagOrani(dto.getVucutYagOrani());
        entity.setKasKutlesi(dto.getKasKutlesi());
        entity.setBelCevresi(dto.getBelCevresi());
        entity.setKalcaCevresi(dto.getKalcaCevresi());
        entity.setGogusCevresi(dto.getGogusCevresi());
        entity.setKolCevresi(dto.getKolCevresi());
        entity.setUylukCevresi(dto.getUylukCevresi());
        entity.setNotlar(dto.getNotlar());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(VucutOlcumu entity, VucutOlcumuDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setOlcumTarihi(dto.getOlcumTarihi());
        entity.setKilo(dto.getKilo());
        entity.setBoy(dto.getBoy());
        entity.setVucutYagOrani(dto.getVucutYagOrani());
        entity.setKasKutlesi(dto.getKasKutlesi());
        entity.setBelCevresi(dto.getBelCevresi());
        entity.setKalcaCevresi(dto.getKalcaCevresi());
        entity.setGogusCevresi(dto.getGogusCevresi());
        entity.setKolCevresi(dto.getKolCevresi());
        entity.setUylukCevresi(dto.getUylukCevresi());
        entity.setNotlar(dto.getNotlar());
    }

    @Override
    protected VucutOlcumuDTO createDTO() {
        return new VucutOlcumuDTO();
    }
}
