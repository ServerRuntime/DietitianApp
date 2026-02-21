package com.dietitianapp.dto;

import com.dietitianapp.domain.Foto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FotoDTO {
    private Long id;
    private Long danisanId;
    
    @NotBlank(message = "Dosya yolu zorunludur")
    private String dosyaYolu;
    
    @NotNull(message = "Çekim tarihi zorunludur")
    private LocalDate cekimTarihi;
    
    @NotNull(message = "Foto tipi zorunludur")
    private Foto.FotoTipi tip;
    
    private String aciklama;
    private Double kilo;
    private Double belCevresi;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
