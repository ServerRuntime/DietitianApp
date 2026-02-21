package com.dietitianapp.mapper;

import com.dietitianapp.domain.Hedef;
import com.dietitianapp.dto.HedefDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class HedefMapper extends AbstractEntityMapper<Hedef, HedefDTO> {

    @Override
    public HedefDTO toDTO(Hedef entity) {
        if (entity == null) return null;
        
        HedefDTO dto = new HedefDTO();
        dto.setId(entity.getId());
        dto.setDanisanId(entity.getDanisan() != null ? entity.getDanisan().getId() : null);
        dto.setBaslik(entity.getBaslik());
        dto.setAciklama(entity.getAciklama());
        dto.setTip(entity.getTip());
        dto.setBaslangicDegeri(entity.getBaslangicDegeri());
        dto.setHedefDegeri(entity.getHedefDegeri());
        dto.setBaslangicTarihi(entity.getBaslangicTarihi());
        dto.setHedefTarihi(entity.getHedefTarihi());
        dto.setDurum(entity.getDurum());
        dto.setGuncelDeger(entity.getGuncelDeger());
        dto.setBirim(entity.getBirim());
        dto.setIlerlemeYuzdesi(entity.getIlerlemeYuzdesi());
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public Hedef toEntity(HedefDTO dto) {
        if (dto == null) return null;
        
        Hedef entity = new Hedef();
        entity.setBaslik(dto.getBaslik());
        entity.setAciklama(dto.getAciklama());
        entity.setTip(dto.getTip());
        entity.setBaslangicDegeri(dto.getBaslangicDegeri());
        entity.setHedefDegeri(dto.getHedefDegeri());
        entity.setBaslangicTarihi(dto.getBaslangicTarihi());
        entity.setHedefTarihi(dto.getHedefTarihi());
        entity.setDurum(dto.getDurum());
        entity.setGuncelDeger(dto.getGuncelDeger());
        entity.setBirim(dto.getBirim());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(Hedef entity, HedefDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setBaslik(dto.getBaslik());
        entity.setAciklama(dto.getAciklama());
        entity.setTip(dto.getTip());
        entity.setBaslangicDegeri(dto.getBaslangicDegeri());
        entity.setHedefDegeri(dto.getHedefDegeri());
        entity.setBaslangicTarihi(dto.getBaslangicTarihi());
        entity.setHedefTarihi(dto.getHedefTarihi());
        entity.setDurum(dto.getDurum());
        entity.setGuncelDeger(dto.getGuncelDeger());
        entity.setBirim(dto.getBirim());
    }

    @Override
    protected HedefDTO createDTO() {
        return new HedefDTO();
    }
}
