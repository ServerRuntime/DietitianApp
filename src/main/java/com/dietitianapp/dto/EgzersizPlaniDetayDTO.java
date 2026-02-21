package com.dietitianapp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EgzersizPlaniDetayDTO {
    private Long id;
    private Long egzersizPlaniId;
    private Long egzersizId;
    
    @NotNull(message = "Gün numarası zorunludur")
    private Integer gunNumarasi;
    
    @NotNull(message = "Set sayısı zorunludur")
    private Integer setSayisi;
    
    @NotNull(message = "Tekrar sayısı zorunludur")
    private Integer tekrarSayisi;
    
    @NotNull(message = "Süre zorunludur")
    private Integer sureDakika;
    
    private Double tahminiKalori;
    private String notlar;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
