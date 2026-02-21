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
public class VucutOlcumuDTO {
    private Long id;
    private Long danisanId;
    
    @NotNull(message = "Ölçüm tarihi zorunludur")
    private LocalDate olcumTarihi;
    
    @NotNull(message = "Kilo zorunludur")
    private Double kilo;
    
    @NotNull(message = "Boy zorunludur")
    private Double boy;
    
    private Double vucutYagOrani;
    private Double kasKutlesi;
    private Double belCevresi;
    private Double kalcaCevresi;
    private Double gogusCevresi;
    private Double kolCevresi;
    private Double uylukCevresi;
    private String notlar;
    
    private Double bmi;
    private Double belKalcaOrani;
    
    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
