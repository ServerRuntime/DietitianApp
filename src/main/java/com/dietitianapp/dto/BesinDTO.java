package com.dietitianapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BesinDTO {

    private Long id;

    @NotBlank(message = "Besin adı zorunludur")
    private String ad;

    @NotNull(message = "Kalori zorunludur")
    private Double kalori;

    @NotNull(message = "Protein zorunludur")
    private Double protein;

    @NotNull(message = "Karbonhidrat zorunludur")
    private Double karbonhidrat;

    @NotNull(message = "Yağ zorunludur")
    private Double yag;

    private Double lif;
    private Double seker;
    private Double sodyum;
    private String aciklama;
    private String kategori;

    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
