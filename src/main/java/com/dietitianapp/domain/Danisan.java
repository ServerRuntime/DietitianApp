package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "danisanlar")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Danisan")
public class Danisan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String telefon;

    @Column(nullable = false)
    private LocalDate dogumTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Cinsiyet cinsiyet;

    @Column(nullable = false)
    private Double boy; // cm

    @Column(nullable = false)
    private Double kilo; // kg

    private String tibbiGecmis;
    private String alerjiler;
    private String notlar;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AktiviteSeviyesi aktiviteSeviyesi;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    public enum Cinsiyet {
        ERKEK, KADIN, DIGER
    }

    public enum AktiviteSeviyesi {
        HAREKETSIZ, AZ_AKTIF, ORTA_AKTIF, COK_AKTIF, EKSTRA_AKTIF
    }
}
