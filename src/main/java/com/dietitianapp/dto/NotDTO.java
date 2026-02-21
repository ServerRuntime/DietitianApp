package com.dietitianapp.dto;

import com.dietitianapp.domain.Not;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotDTO {
    private Long id;
    private Long danisanId;
    
    @NotBlank(message = "Başlık zorunludur")
    private String baslik;
    
    @NotBlank(message = "İçerik zorunludur")
    private String icerik;
    
    @NotNull(message = "Not tipi zorunludur")
    private Not.NotTipi tip;
    
    @NotNull(message = "Tarih zorunludur")
    private LocalDateTime tarih;
    
    private Long randevuId;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
