package com.dietitianapp.mapper;

import com.dietitianapp.domain.Foto;
import com.dietitianapp.dto.FotoDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class FotoMapper extends AbstractEntityMapper<Foto, FotoDTO> {

    @Override
    public FotoDTO toDTO(Foto entity) {
        if (entity == null) return null;
        
        FotoDTO dto = new FotoDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setDosyaYolu(entity.getDosyaYolu());
        dto.setCekimTarihi(entity.getCekimTarihi());
        dto.setTip(entity.getTip());
        dto.setAciklama(entity.getAciklama());
        dto.setKilo(entity.getKilo());
        dto.setBelCevresi(entity.getBelCevresi());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public Foto toEntity(FotoDTO dto) {
        if (dto == null) return null;
        
        Foto entity = new Foto();
        entity.setDosyaYolu(dto.getDosyaYolu());
        entity.setCekimTarihi(dto.getCekimTarihi());
        entity.setTip(dto.getTip());
        entity.setAciklama(dto.getAciklama());
        entity.setKilo(dto.getKilo());
        entity.setBelCevresi(dto.getBelCevresi());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(Foto entity, FotoDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setDosyaYolu(dto.getDosyaYolu());
        entity.setCekimTarihi(dto.getCekimTarihi());
        entity.setTip(dto.getTip());
        entity.setAciklama(dto.getAciklama());
        entity.setKilo(dto.getKilo());
        entity.setBelCevresi(dto.getBelCevresi());
    }

    @Override
    protected FotoDTO createDTO() {
        return new FotoDTO();
    }
}
