package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.GunlukBeslenme;
import com.dietitianapp.domain.VucutOlcumu;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.GunlukBeslenmeRepository;
import com.dietitianapp.repository.VucutOlcumuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RaporlamaService {

    private final DanisanRepository danisanRepository;
    private final VucutOlcumuRepository vucutOlcumuRepository;
    private final GunlukBeslenmeRepository gunlukBeslenmeRepository;

    @Transactional(readOnly = true)
    public Map<String, Object> ilerlemeRaporu(Long danisanId, LocalDate baslangicTarihi, LocalDate bitisTarihi) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));

        List<VucutOlcumu> olcumler = vucutOlcumuRepository.findByDanisanAndOlcumTarihiBetween(
                danisan, baslangicTarihi, bitisTarihi);

        List<GunlukBeslenme> beslenmeler = gunlukBeslenmeRepository.findByDanisanAndTarihBetween(
                danisan, baslangicTarihi, bitisTarihi);

        Map<String, Object> rapor = new HashMap<>();
        
        // Vücut ölçümleri analizi
        if (!olcumler.isEmpty()) {
            VucutOlcumu ilkOlcum = olcumler.get(olcumler.size() - 1);
            VucutOlcumu sonOlcum = olcumler.get(0);
            
            rapor.put("ilkOlcum", Map.of(
                    "tarih", ilkOlcum.getOlcumTarihi(),
                    "kilo", ilkOlcum.getKilo(),
                    "belCevresi", ilkOlcum.getBelCevresi()
            ));
            
            rapor.put("sonOlcum", Map.of(
                    "tarih", sonOlcum.getOlcumTarihi(),
                    "kilo", sonOlcum.getKilo(),
                    "belCevresi", sonOlcum.getBelCevresi()
            ));
            
            rapor.put("kiloDegisimi", sonOlcum.getKilo() - ilkOlcum.getKilo());
            rapor.put("belCevresiDegisimi", sonOlcum.getBelCevresi() - ilkOlcum.getBelCevresi());
        }

        // Beslenme analizi
        if (!beslenmeler.isEmpty()) {
            double ortalamaKalori = beslenmeler.stream()
                    .mapToDouble(GunlukBeslenme::getToplamKalori)
                    .average()
                    .orElse(0.0);
            
            double ortalamaProtein = beslenmeler.stream()
                    .mapToDouble(GunlukBeslenme::getToplamProtein)
                    .average()
                    .orElse(0.0);
            
            rapor.put("ortalamaGunlukKalori", ortalamaKalori);
            rapor.put("ortalamaGunlukProtein", ortalamaProtein);
            rapor.put("toplamGunSayisi", beslenmeler.size());
        }

        return rapor;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> beslenmeAnalizi(Long danisanId, LocalDate baslangicTarihi, LocalDate bitisTarihi) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));

        List<GunlukBeslenme> beslenmeler = gunlukBeslenmeRepository.findByDanisanAndTarihBetween(
                danisan, baslangicTarihi, bitisTarihi);

        Map<String, Object> analiz = new HashMap<>();
        
        if (!beslenmeler.isEmpty()) {
            analiz.put("toplamGun", beslenmeler.size());
            analiz.put("ortalamaKalori", beslenmeler.stream().mapToDouble(GunlukBeslenme::getToplamKalori).average().orElse(0.0));
            analiz.put("ortalamaProtein", beslenmeler.stream().mapToDouble(GunlukBeslenme::getToplamProtein).average().orElse(0.0));
            analiz.put("ortalamaKarbonhidrat", beslenmeler.stream().mapToDouble(GunlukBeslenme::getToplamKarbonhidrat).average().orElse(0.0));
            analiz.put("ortalamaYag", beslenmeler.stream().mapToDouble(GunlukBeslenme::getToplamYag).average().orElse(0.0));
        }

        return analiz;
    }
}
