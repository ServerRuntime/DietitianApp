package com.dietitianapp.mapper;

import com.dietitianapp.domain.GunlukBeslenme;
import com.dietitianapp.dto.GunlukBeslenmeDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class GunlukBeslenmeMapper extends AbstractEntityMapper<GunlukBeslenme, GunlukBeslenmeDTO> {

    @Override
    public GunlukBeslenmeDTO toDTO(GunlukBeslenme entity) {
        if (entity == null) return null;
        
        GunlukBeslenmeDTO dto = new GunlukBeslenmeDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setTarih(entity.getTarih());
        dto.setToplamKalori(entity.getToplamKalori());
        dto.setToplamProtein(entity.getToplamProtein());
        dto.setToplamKarbonhidrat(entity.getToplamKarbonhidrat());
        dto.setToplamYag(entity.getToplamYag());
        dto.setSuMiktari(entity.getSuMiktari());
        dto.setNotlar(entity.getNotlar());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public GunlukBeslenme toEntity(GunlukBeslenmeDTO dto) {
        if (dto == null) return null;
        
        GunlukBeslenme entity = new GunlukBeslenme();
        entity.setTarih(dto.getTarih());
        entity.setSuMiktari(dto.getSuMiktari());
        entity.setNotlar(dto.getNotlar());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(GunlukBeslenme entity, GunlukBeslenmeDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setTarih(dto.getTarih());
        entity.setSuMiktari(dto.getSuMiktari());
        entity.setNotlar(dto.getNotlar());
    }

    @Override
    protected GunlukBeslenmeDTO createDTO() {
        return new GunlukBeslenmeDTO();
    }
}
