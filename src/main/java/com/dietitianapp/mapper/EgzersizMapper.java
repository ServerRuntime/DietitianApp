package com.dietitianapp.mapper;

import com.dietitianapp.domain.Egzersiz;
import com.dietitianapp.dto.EgzersizDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class EgzersizMapper extends AbstractEntityMapper<Egzersiz, EgzersizDTO> {

    @Override
    public EgzersizDTO toDTO(Egzersiz entity) {
        if (entity == null) return null;
        
        EgzersizDTO dto = new EgzersizDTO();
        dto.setId(entity.getId());
        dto.setAd(entity.getAd());
        dto.setAciklama(entity.getAciklama());
        dto.setTip(entity.getTip());
        dto.setKasGrubu(entity.getKasGrubu());
        dto.setDakikaBasinaKalori(entity.getDakikaBasinaKalori());
        dto.setZorluk(entity.getZorluk());
        dto.setKategori(entity.getKategori());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public Egzersiz toEntity(EgzersizDTO dto) {
        if (dto == null) return null;
        
        Egzersiz entity = new Egzersiz();
        entity.setAd(dto.getAd());
        entity.setAciklama(dto.getAciklama());
        entity.setTip(dto.getTip());
        entity.setKasGrubu(dto.getKasGrubu());
        entity.setDakikaBasinaKalori(dto.getDakikaBasinaKalori());
        entity.setZorluk(dto.getZorluk());
        entity.setKategori(dto.getKategori());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(Egzersiz entity, EgzersizDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setAd(dto.getAd());
        entity.setAciklama(dto.getAciklama());
        entity.setTip(dto.getTip());
        entity.setKasGrubu(dto.getKasGrubu());
        entity.setDakikaBasinaKalori(dto.getDakikaBasinaKalori());
        entity.setZorluk(dto.getZorluk());
        entity.setKategori(dto.getKategori());
    }

    @Override
    protected EgzersizDTO createDTO() {
        return new EgzersizDTO();
    }
}
