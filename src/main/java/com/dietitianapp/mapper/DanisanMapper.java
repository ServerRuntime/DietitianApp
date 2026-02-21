package com.dietitianapp.mapper;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.dto.DanisanDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class DanisanMapper extends AbstractEntityMapper<Danisan, DanisanDTO> {

    @Override
    public DanisanDTO toDTO(Danisan entity) {
        if (entity == null) {
            return null;
        }

        DanisanDTO dto = new DanisanDTO();
        dto.setId(entity.getId());
        dto.setAd(entity.getAd());
        dto.setSoyad(entity.getSoyad());
        dto.setEmail(entity.getEmail());
        dto.setTelefon(entity.getTelefon());
        dto.setDogumTarihi(entity.getDogumTarihi());
        dto.setCinsiyet(entity.getCinsiyet());
        dto.setBoy(entity.getBoy());
        dto.setKilo(entity.getKilo());
        dto.setTibbiGecmis(entity.getTibbiGecmis());
        dto.setAlerjiler(entity.getAlerjiler());
        dto.setNotlar(entity.getNotlar());
        dto.setAktiviteSeviyesi(entity.getAktiviteSeviyesi());

        // Audit fields
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }

        return dto;
    }

    @Override
    public Danisan toEntity(DanisanDTO dto) {
        if (dto == null) {
            return null;
        }

        Danisan entity = new Danisan();
        entity.setAd(dto.getAd());
        entity.setSoyad(dto.getSoyad());
        entity.setEmail(dto.getEmail());
        entity.setTelefon(dto.getTelefon());
        entity.setDogumTarihi(dto.getDogumTarihi());
        entity.setCinsiyet(dto.getCinsiyet());
        entity.setBoy(dto.getBoy());
        entity.setKilo(dto.getKilo());
        entity.setTibbiGecmis(dto.getTibbiGecmis());
        entity.setAlerjiler(dto.getAlerjiler());
        entity.setNotlar(dto.getNotlar());
        entity.setAktiviteSeviyesi(dto.getAktiviteSeviyesi());

        return entity;
    }

    @Override
    public void updateEntityFromDTO(Danisan entity, DanisanDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setAd(dto.getAd());
        entity.setSoyad(dto.getSoyad());
        entity.setEmail(dto.getEmail());
        entity.setTelefon(dto.getTelefon());
        entity.setDogumTarihi(dto.getDogumTarihi());
        entity.setCinsiyet(dto.getCinsiyet());
        entity.setBoy(dto.getBoy());
        entity.setKilo(dto.getKilo());
        entity.setTibbiGecmis(dto.getTibbiGecmis());
        entity.setAlerjiler(dto.getAlerjiler());
        entity.setNotlar(dto.getNotlar());
        entity.setAktiviteSeviyesi(dto.getAktiviteSeviyesi());
    }

    @Override
    protected DanisanDTO createDTO() {
        return new DanisanDTO();
    }
}
