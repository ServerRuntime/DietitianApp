package com.dietitianapp.dto;

import com.dietitianapp.domain.Egzersiz;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EgzersizDTO {
    private Long id;
    
    @NotBlank(message = "Egzersiz adı zorunludur")
    private String ad;
    
    @NotBlank(message = "Açıklama zorunludur")
    private String aciklama;
    
    @NotNull(message = "Egzersiz tipi zorunludur")
    private Egzersiz.EgzersizTipi tip;
    
    @NotBlank(message = "Kas grubu zorunludur")
    private String kasGrubu;
    
    @NotNull(message = "Dakika başına kalori zorunludur")
    private Double dakikaBasinaKalori;
    
    private String zorluk;
    private String kategori;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
