package com.dietitianapp.service;

import com.dietitianapp.domain.Danisan;
import com.dietitianapp.domain.Randevu;
import com.dietitianapp.domain.SuTuketimi;
import com.dietitianapp.repository.DanisanRepository;
import com.dietitianapp.repository.RandevuRepository;
import com.dietitianapp.repository.SuTuketimiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BildirimService {

    private final RandevuRepository randevuRepository;
    private final SuTuketimiRepository suTuketimiRepository;
    private final DanisanRepository danisanRepository;

    @Transactional(readOnly = true)
    public List<Map<String, Object>> yaklasanRandevular(Long danisanId, int gunSayisi) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));

        LocalDateTime baslangic = LocalDateTime.now();
        LocalDateTime bitis = baslangic.plusDays(gunSayisi);

        List<Randevu> randevular = randevuRepository.findByRandevuTarihiBetween(baslangic, bitis);
        
        List<Map<String, Object>> bildirimler = new ArrayList<>();
        for (Randevu randevu : randevular) {
            if (randevu.getDanisan().getId().equals(danisanId)) {
                Map<String, Object> bildirim = new HashMap<>();
                bildirim.put("tip", "RANDEVU_HATIRLATMA");
                bildirim.put("mesaj", "Yaklaşan randevunuz: " + randevu.getRandevuTarihi());
                bildirim.put("tarih", randevu.getRandevuTarihi());
                bildirimler.add(bildirim);
            }
        }
        
        return bildirimler;
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> suIcmeHatirlatmalari(Long danisanId) {
        Danisan danisan = danisanRepository.findById(danisanId)
                .orElseThrow(() -> new RuntimeException("Danışan bulunamadı: " + danisanId));

        LocalDate bugun = LocalDate.now();
        Integer gunlukToplam = suTuketimiRepository.gunlukToplamSuTuketimi(danisan, bugun);
        
        List<Map<String, Object>> bildirimler = new ArrayList<>();
        
        // Hedef su tüketimi (örnek: 2000ml)
        int hedefSu = 2000;
        
        if (gunlukToplam == null || gunlukToplam < hedefSu) {
            Map<String, Object> bildirim = new HashMap<>();
            bildirim.put("tip", "SU_ICME_HATIRLATMA");
            bildirim.put("mesaj", "Bugün " + (gunlukToplam != null ? gunlukToplam : 0) + " ml su içtiniz. Hedef: " + hedefSu + " ml");
            bildirim.put("tuketilen", gunlukToplam != null ? gunlukToplam : 0);
            bildirim.put("hedef", hedefSu);
            bildirimler.add(bildirim);
        }
        
        return bildirimler;
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> tumBildirimler(Long danisanId) {
        List<Map<String, Object>> tumBildirimler = new ArrayList<>();
        tumBildirimler.addAll(yaklasanRandevular(danisanId, 7));
        tumBildirimler.addAll(suIcmeHatirlatmalari(danisanId));
        return tumBildirimler;
    }
}
