package com.dietitianapp.dto;

import com.dietitianapp.domain.EgzersizPlani;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EgzersizPlaniDTO {
    private Long id;
    private Long danisanId;
    
    @NotBlank(message = "Plan adı zorunludur")
    private String ad;
    
    @NotNull(message = "Başlangıç tarihi zorunludur")
    private LocalDate baslangicTarihi;
    
    @NotNull(message = "Bitiş tarihi zorunludur")
    private LocalDate bitisTarihi;
    
    private Integer sureGun;
    
    @NotNull(message = "Durum zorunludur")
    private EgzersizPlani.EgzersizPlaniDurumu durum;
    
    private String notlar;
    private String hedefler;
    
    private List<EgzersizPlaniDetayDTO> detaylar = new ArrayList<>();
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
