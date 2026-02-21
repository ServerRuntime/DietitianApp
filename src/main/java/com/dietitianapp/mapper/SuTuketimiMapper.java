package com.dietitianapp.mapper;

import com.dietitianapp.domain.SuTuketimi;
import com.dietitianapp.dto.SuTuketimiDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class SuTuketimiMapper extends AbstractEntityMapper<SuTuketimi, SuTuketimiDTO> {

    @Override
    public SuTuketimiDTO toDTO(SuTuketimi entity) {
        if (entity == null) return null;
        
        SuTuketimiDTO dto = new SuTuketimiDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setTarih(entity.getTarih());
        dto.setMiktar(entity.getMiktar());
        dto.setIcmeZamani(entity.getIcmeZamani());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public SuTuketimi toEntity(SuTuketimiDTO dto) {
        if (dto == null) return null;
        
        SuTuketimi entity = new SuTuketimi();
        entity.setTarih(dto.getTarih());
        entity.setMiktar(dto.getMiktar());
        entity.setIcmeZamani(dto.getIcmeZamani());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(SuTuketimi entity, SuTuketimiDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setTarih(dto.getTarih());
        entity.setMiktar(dto.getMiktar());
        entity.setIcmeZamani(dto.getIcmeZamani());
    }

    @Override
    protected SuTuketimiDTO createDTO() {
        return new SuTuketimiDTO();
    }
}
