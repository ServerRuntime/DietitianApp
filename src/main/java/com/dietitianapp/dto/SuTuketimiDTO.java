package com.dietitianapp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SuTuketimiDTO {
    private Long id;
    private Long danisanId;
    
    @NotNull(message = "Tarih zorunludur")
    private LocalDate tarih;
    
    @NotNull(message = "Miktar zorunludur")
    private Integer miktar;
    
    private LocalDateTime icmeZamani;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
