package com.dietitianapp.mapper;

import com.dietitianapp.domain.Besin;
import com.dietitianapp.dto.BesinDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class BesinMapper extends AbstractEntityMapper<Besin, BesinDTO> {

    @Override
    public BesinDTO toDTO(Besin entity) {
        if (entity == null) {
            return null;
        }

        BesinDTO dto = new BesinDTO();
        dto.setId(entity.getId());
        dto.setAd(entity.getAd());
        dto.setKalori(entity.getKalori());
        dto.setProtein(entity.getProtein());
        dto.setKarbonhidrat(entity.getKarbonhidrat());
        dto.setYag(entity.getYag());
        dto.setLif(entity.getLif());
        dto.setSeker(entity.getSeker());
        dto.setSodyum(entity.getSodyum());
        dto.setAciklama(entity.getAciklama());
        dto.setKategori(entity.getKategori());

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
    public Besin toEntity(BesinDTO dto) {
        if (dto == null) {
            return null;
        }

        Besin entity = new Besin();
        entity.setAd(dto.getAd());
        entity.setKalori(dto.getKalori());
        entity.setProtein(dto.getProtein());
        entity.setKarbonhidrat(dto.getKarbonhidrat());
        entity.setYag(dto.getYag());
        entity.setLif(dto.getLif());
        entity.setSeker(dto.getSeker());
        entity.setSodyum(dto.getSodyum());
        entity.setAciklama(dto.getAciklama());
        entity.setKategori(dto.getKategori());

        return entity;
    }

    @Override
    public void updateEntityFromDTO(Besin entity, BesinDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setAd(dto.getAd());
        entity.setKalori(dto.getKalori());
        entity.setProtein(dto.getProtein());
        entity.setKarbonhidrat(dto.getKarbonhidrat());
        entity.setYag(dto.getYag());
        entity.setLif(dto.getLif());
        entity.setSeker(dto.getSeker());
        entity.setSodyum(dto.getSodyum());
        entity.setAciklama(dto.getAciklama());
        entity.setKategori(dto.getKategori());
    }

    @Override
    protected BesinDTO createDTO() {
        return new BesinDTO();
    }
}
