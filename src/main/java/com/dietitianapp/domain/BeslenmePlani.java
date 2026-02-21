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
@Table(name = "beslenme_planlari")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("BeslenmePlani")
public class BeslenmePlani {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private LocalDate baslangicTarihi;

    @Column(nullable = false)
    private LocalDate bitisTarihi;

    @Column(nullable = false)
    private Integer sureGun;

    @Column(nullable = false)
    private Double hedefKalori; // Günlük hedef

    @Column(nullable = false)
    private Double hedefProtein; // Günlük gram

    @Column(nullable = false)
    private Double hedefKarbonhidrat; // Günlük gram

    @Column(nullable = false)
    private Double hedefYag; // Günlük gram

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BeslenmePlaniDurumu durum;

    private String notlar;
    private String hedefler; // Danışan hedefleri

    @OneToMany(mappedBy = "beslenmePlani", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BeslenmePlaniOgun> ogunler = new ArrayList<>();

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (durum == null) {
            durum = BeslenmePlaniDurumu.AKTIF;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    public enum BeslenmePlaniDurumu {
        AKTIF, TAMAMLANDI, IPTAL, DURDURULDU
    }
}
