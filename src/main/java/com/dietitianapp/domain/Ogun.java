package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ogunler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Ogun")
public class Ogun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OgunTipi ogunTipi;

    private String aciklama;
    private String talimatlar; // Pişirme talimatları

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "ogun_besinler",
            joinColumns = @JoinColumn(name = "ogun_id"),
            inverseJoinColumns = @JoinColumn(name = "besin_id")
    )
    private List<Besin> besinler = new ArrayList<>();

    @Column(nullable = false)
    private Double toplamKalori;

    @Column(nullable = false)
    private Double toplamProtein;

    @Column(nullable = false)
    private Double toplamKarbonhidrat;

    @Column(nullable = false)
    private Double toplamYag;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        besinDegerleriniHesapla();
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
        besinDegerleriniHesapla();
    }

    private void besinDegerleriniHesapla() {
        if (besinler != null && !besinler.isEmpty()) {
            toplamKalori = besinler.stream().mapToDouble(Besin::getKalori).sum();
            toplamProtein = besinler.stream().mapToDouble(Besin::getProtein).sum();
            toplamKarbonhidrat = besinler.stream().mapToDouble(Besin::getKarbonhidrat).sum();
            toplamYag = besinler.stream().mapToDouble(Besin::getYag).sum();
        } else {
            toplamKalori = 0.0;
            toplamProtein = 0.0;
            toplamKarbonhidrat = 0.0;
            toplamYag = 0.0;
        }
    }

    public enum OgunTipi {
        KAHVALTI, OGLEN, AKSAM, ARA_OGUN
    }
}
