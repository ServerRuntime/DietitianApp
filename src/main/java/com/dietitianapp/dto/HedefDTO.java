package com.dietitianapp.dto;

import com.dietitianapp.domain.Hedef;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HedefDTO {
    private Long id;
    private Long danisanId;
    
    @NotNull(message = "Başlık zorunludur")
    private String baslik;
    
    @NotNull(message = "Açıklama zorunludur")
    private String aciklama;
    
    @NotNull(message = "Hedef tipi zorunludur")
    private Hedef.HedefTipi tip;
    
    @NotNull(message = "Başlangıç değeri zorunludur")
    private Double baslangicDegeri;
    
    @NotNull(message = "Hedef değeri zorunludur")
    private Double hedefDegeri;
    
    @NotNull(message = "Başlangıç tarihi zorunludur")
    private LocalDate baslangicTarihi;
    
    @NotNull(message = "Hedef tarihi zorunludur")
    private LocalDate hedefTarihi;
    
    @NotNull(message = "Durum zorunludur")
    private Hedef.HedefDurumu durum;
    
    private Double guncelDeger;
    private String birim;
    private Double ilerlemeYuzdesi;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
