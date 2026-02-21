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
@Table(name = "egzersiz_planlari")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("EgzersizPlani")
public class EgzersizPlani {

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

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EgzersizPlaniDurumu durum;

    private String notlar;
    private String hedefler;

    @OneToMany(mappedBy = "egzersizPlani", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EgzersizPlaniDetay> detaylar = new ArrayList<>();

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (durum == null) {
            durum = EgzersizPlaniDurumu.AKTIF;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    public enum EgzersizPlaniDurumu {
        AKTIF, TAMAMLANDI, IPTAL, DURDURULDU
    }
}
