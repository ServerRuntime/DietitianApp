package com.dietitianapp.dto;

import com.dietitianapp.domain.Tarif;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarifDTO {
    private Long id;
    
    @NotBlank(message = "Tarif adı zorunludur")
    private String ad;
    
    @NotBlank(message = "Açıklama zorunludur")
    private String aciklama;
    
    @NotBlank(message = "Malzemeler zorunludur")
    private String malzemeler;
    
    @NotBlank(message = "Yapılış zorunludur")
    private String yapilis;
    
    @NotNull(message = "Kişi sayısı zorunludur")
    private Integer kisiSayisi;
    
    @NotNull(message = "Hazırlık süresi zorunludur")
    private Integer hazirlikSuresi;
    
    @NotNull(message = "Pişirme süresi zorunludur")
    private Integer pisirmeSuresi;
    
    private Double toplamKalori;
    private Double toplamProtein;
    private Double toplamKarbonhidrat;
    private Double toplamYag;
    private String kategori;
    private String zorluk;
    private String resimYolu;
    
    private List<Long> besinIdleri = new ArrayList<>();
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
