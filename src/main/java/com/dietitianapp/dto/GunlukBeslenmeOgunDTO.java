package com.dietitianapp.dto;

import com.dietitianapp.domain.GunlukBeslenmeOgun;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GunlukBeslenmeOgunDTO {
    private Long id;
    private Long gunlukBeslenmeId;
    private Long ogunId;
    
    @NotNull(message = "Öğün tipi zorunludur")
    private GunlukBeslenmeOgun.OgunTipi ogunTipi;
    
    @NotNull(message = "Porsiyon zorunludur")
    private Integer porsiyon;
    
    private Double toplamKalori;
    private Double toplamProtein;
    private Double toplamKarbonhidrat;
    private Double toplamYag;
    private String notlar;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
