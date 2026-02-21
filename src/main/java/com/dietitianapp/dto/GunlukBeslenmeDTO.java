package com.dietitianapp.dto;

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
public class GunlukBeslenmeDTO {
    private Long id;
    private Long danisanId;
    
    @NotNull(message = "Tarih zorunludur")
    private LocalDate tarih;
    
    private List<GunlukBeslenmeOgunDTO> ogunler = new ArrayList<>();
    
    private Double toplamKalori;
    private Double toplamProtein;
    private Double toplamKarbonhidrat;
    private Double toplamYag;
    private Integer suMiktari;
    private String notlar;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
