package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "gunluk_beslenmeler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("GunlukBeslenme")
public class GunlukBeslenme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private LocalDate tarih;

    @OneToMany(mappedBy = "gunlukBeslenme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GunlukBeslenmeOgun> ogunler = new ArrayList<>();

    @Column(nullable = false)
    private Double toplamKalori;

    @Column(nullable = false)
    private Double toplamProtein;

    @Column(nullable = false)
    private Double toplamKarbonhidrat;

    @Column(nullable = false)
    private Double toplamYag;

    private Integer suMiktari; // ml
    private String notlar;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        hesaplaToplamlar();
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
        hesaplaToplamlar();
    }

    private void hesaplaToplamlar() {
        if (ogunler != null && !ogunler.isEmpty()) {
            toplamKalori = ogunler.stream().mapToDouble(GunlukBeslenmeOgun::getToplamKalori).sum();
            toplamProtein = ogunler.stream().mapToDouble(GunlukBeslenmeOgun::getToplamProtein).sum();
            toplamKarbonhidrat = ogunler.stream().mapToDouble(GunlukBeslenmeOgun::getToplamKarbonhidrat).sum();
            toplamYag = ogunler.stream().mapToDouble(GunlukBeslenmeOgun::getToplamYag).sum();
        } else {
            toplamKalori = 0.0;
            toplamProtein = 0.0;
            toplamKarbonhidrat = 0.0;
            toplamYag = 0.0;
        }
    }
}
