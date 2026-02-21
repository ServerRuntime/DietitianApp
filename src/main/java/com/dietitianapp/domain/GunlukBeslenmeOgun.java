package com.dietitianapp.domain;

import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "gunluk_beslenme_ogunler")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GunlukBeslenmeOgun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gunluk_beslenme_id", nullable = false)
    private GunlukBeslenme gunlukBeslenme;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ogun_id", nullable = false)
    private Ogun ogun;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OgunTipi ogunTipi;

    @Column(nullable = false)
    private Integer porsiyon; // Kaç porsiyon

    @Column(nullable = false)
    private Double toplamKalori;

    @Column(nullable = false)
    private Double toplamProtein;

    @Column(nullable = false)
    private Double toplamKarbonhidrat;

    @Column(nullable = false)
    private Double toplamYag;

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
        if (ogun != null && porsiyon != null) {
            toplamKalori = ogun.getToplamKalori() * porsiyon;
            toplamProtein = ogun.getToplamProtein() * porsiyon;
            toplamKarbonhidrat = ogun.getToplamKarbonhidrat() * porsiyon;
            toplamYag = ogun.getToplamYag() * porsiyon;
        }
    }

    public enum OgunTipi {
        KAHVALTI, OGLEN, AKSAM, ARA_OGUN
    }
}
