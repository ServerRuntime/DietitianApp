package com.dietitianapp.mapper;

import com.dietitianapp.domain.Tarif;
import com.dietitianapp.dto.TarifDTO;
import io.manuelmapper.mapper.AbstractEntityMapper;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class TarifMapper extends AbstractEntityMapper<Tarif, TarifDTO> {

    @Override
    public TarifDTO toDTO(Tarif entity) {
        if (entity == null) return null;
        
        TarifDTO dto = new TarifDTO();
        dto.setId(entity.getId());
        dto.setAd(entity.getAd());
        dto.setAciklama(entity.getAciklama());
        dto.setMalzemeler(entity.getMalzemeler());
        dto.setYapilis(entity.getYapilis());
        dto.setKisiSayisi(entity.getKisiSayisi());
        dto.setHazirlikSuresi(entity.getHazirlikSuresi());
        dto.setPisirmeSuresi(entity.getPisirmeSuresi());
        dto.setToplamKalori(entity.getToplamKalori());
        dto.setToplamProtein(entity.getToplamProtein());
        dto.setToplamKarbonhidrat(entity.getToplamKarbonhidrat());
        dto.setToplamYag(entity.getToplamYag());
        dto.setKategori(entity.getKategori());
        dto.setZorluk(entity.getZorluk());
        dto.setResimYolu(entity.getResimYolu());
        
        if (entity.getBesinler() != null) {
            dto.setBesinIdleri(entity.getBesinler().stream()
                    .map(besin -> besin.getId())
                    .collect(Collectors.toList()));
        }
        
        if (entity.getAuditFields() != null) {
            dto.setOlusturmaTarihi(entity.getAuditFields().getCreatedAt());
            dto.setGuncellemeTarihi(entity.getAuditFields().getUpdatedAt());
            dto.setOlusturanKullanici(entity.getAuditFields().getCreatedBy());
            dto.setGuncelleyenKullanici(entity.getAuditFields().getUpdatedBy());
        }
        
        return dto;
    }

    @Override
    public Tarif toEntity(TarifDTO dto) {
        if (dto == null) return null;
        
        Tarif entity = new Tarif();
        entity.setAd(dto.getAd());
        entity.setAciklama(dto.getAciklama());
        entity.setMalzemeler(dto.getMalzemeler());
        entity.setYapilis(dto.getYapilis());
        entity.setKisiSayisi(dto.getKisiSayisi());
        entity.setHazirlikSuresi(dto.getHazirlikSuresi());
        entity.setPisirmeSuresi(dto.getPisirmeSuresi());
        entity.setToplamKalori(dto.getToplamKalori());
        entity.setToplamProtein(dto.getToplamProtein());
        entity.setToplamKarbonhidrat(dto.getToplamKarbonhidrat());
        entity.setToplamYag(dto.getToplamYag());
        entity.setKategori(dto.getKategori());
        entity.setZorluk(dto.getZorluk());
        entity.setResimYolu(dto.getResimYolu());
        
        return entity;
    }

    @Override
    public void updateEntityFromDTO(Tarif entity, TarifDTO dto) {
        if (entity == null || dto == null) return;
        
        entity.setAd(dto.getAd());
        entity.setAciklama(dto.getAciklama());
        entity.setMalzemeler(dto.getMalzemeler());
        entity.setYapilis(dto.getYapilis());
        entity.setKisiSayisi(dto.getKisiSayisi());
        entity.setHazirlikSuresi(dto.getHazirlikSuresi());
        entity.setPisirmeSuresi(dto.getPisirmeSuresi());
        entity.setToplamKalori(dto.getToplamKalori());
        entity.setToplamProtein(dto.getToplamProtein());
        entity.setToplamKarbonhidrat(dto.getToplamKarbonhidrat());
        entity.setToplamYag(dto.getToplamYag());
        entity.setKategori(dto.getKategori());
        entity.setZorluk(dto.getZorluk());
        entity.setResimYolu(dto.getResimYolu());
    }

    @Override
    protected TarifDTO createDTO() {
        return new TarifDTO();
    }
}
