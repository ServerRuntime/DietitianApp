package com.dietitianapp.mapper;

import com.dietitianapp.domain.Not;
import com.dietitianapp.dto.NotDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class NotMapper extends AbstractEntityMapper<Not, NotDTO> {

    @Override
    public NotDTO toDTO(Not entity) {
        if (entity == null) return null;
        
        NotDTO dto = new NotDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setBaslik(entity.getBaslik());
        dto.setIcerik(entity.getIcerik());
        dto.setTip(entity.getTip());
        dto.setTarih(entity.getTarih());
        dto.setRandevuId(entity.getRandevuId());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public Not toEntity(NotDTO dto) {
        if (dto == null) return null;
        
        Not entity = new Not();
        entity.setBaslik(dto.getBaslik());
        entity.setIcerik(dto.getIcerik());
        entity.setTip(dto.getTip());
        entity.setTarih(dto.getTarih());
        entity.setRandevuId(dto.getRandevuId());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(Not entity, NotDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setBaslik(dto.getBaslik());
        entity.setIcerik(dto.getIcerik());
        entity.setTip(dto.getTip());
        entity.setTarih(dto.getTarih());
        entity.setRandevuId(dto.getRandevuId());
    }

    @Override
    protected NotDTO createDTO() {
        return new NotDTO();
    }
}
