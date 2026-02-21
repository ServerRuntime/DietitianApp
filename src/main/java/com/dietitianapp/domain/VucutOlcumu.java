package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "vucut_olcumleri")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("VucutOlcumu")
public class VucutOlcumu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private LocalDate olcumTarihi;

    @Column(nullable = false)
    private Double kilo; // kg

    @Column(nullable = false)
    private Double boy; // cm

    private Double vucutYagOrani; // %
    private Double kasKutlesi; // kg
    private Double belCevresi; // cm
    private Double kalcaCevresi; // cm
    private Double gogusCevresi; // cm
    private Double kolCevresi; // cm
    private Double uylukCevresi; // cm

    private String notlar;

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

    // BMI hesaplama
    public Double getBMI() {
        if (boy != null && boy > 0 && kilo != null) {
            double boyMetre = boy / 100.0;
            return kilo / (boyMetre * boyMetre);
        }
        return null;
    }

    // Bel/Kalça oranı
    public Double getBelKalcaOrani() {
        if (belCevresi != null && kalcaCevresi != null && kalcaCevresi > 0) {
            return belCevresi / kalcaCevresi;
        }
        return null;
    }
}
