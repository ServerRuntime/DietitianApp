package com.dietitianapp.dto;

import com.dietitianapp.domain.Danisan;
import jakarta.validation.constraints.Email;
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
public class DanisanDTO {

    private Long id;

    @NotBlank(message = "Ad zorunludur")
    private String ad;

    @NotBlank(message = "Soyad zorunludur")
    private String soyad;

    @NotBlank(message = "Email zorunludur")
    @Email(message = "Email geçerli olmalıdır")
    private String email;

    @NotBlank(message = "Telefon zorunludur")
    private String telefon;

    @NotNull(message = "Doğum tarihi zorunludur")
    private LocalDate dogumTarihi;

    @NotNull(message = "Cinsiyet zorunludur")
    private Danisan.Cinsiyet cinsiyet;

    @NotNull(message = "Boy zorunludur")
    private Double boy;

    @NotNull(message = "Kilo zorunludur")
    private Double kilo;

    private String tibbiGecmis;
    private String alerjiler;
    private String notlar;

    @NotNull(message = "Aktivite seviyesi zorunludur")
    private Danisan.AktiviteSeviyesi aktiviteSeviyesi;

    private LocalDateTime olusturmaTarihi;
    private LocalDateTime guncellemeTarihi;
    private String olusturanKullanici;
    private String guncelleyenKullanici;
}
