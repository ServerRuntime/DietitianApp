package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "hedefler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Hedef")
public class Hedef {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private String baslik;

    @Column(nullable = false, length = 1000)
    private String aciklama;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HedefTipi tip;

    @Column(nullable = false)
    private Double baslangicDegeri;

    @Column(nullable = false)
    private Double hedefDegeri;

    @Column(nullable = false)
    private LocalDate baslangicTarihi;

    @Column(nullable = false)
    private LocalDate hedefTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HedefDurumu durum;

    private Double guncelDeger;
    private String birim; // kg, cm, %, vb.

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (durum == null) {
            durum = HedefDurumu.AKTIF;
        }
        if (guncelDeger == null) {
            guncelDeger = baslangicDegeri;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    // İlerleme yüzdesi hesaplama
    public Double getIlerlemeYuzdesi() {
        if (baslangicDegeri != null && hedefDegeri != null && guncelDeger != null) {
            double fark = hedefDegeri - baslangicDegeri;
            if (fark != 0) {
                double ilerleme = guncelDeger - baslangicDegeri;
                return (ilerleme / fark) * 100;
            }
        }
        return 0.0;
    }

    public enum HedefTipi {
        KILO_VERME, KILO_ALMA, KAS_ARTIRMA, YAG_AZALTMA, BEL_CEVRESI_AZALTMA, DIGER
    }

    public enum HedefDurumu {
        AKTIF, TAMAMLANDI, IPTAL, DURDURULDU
    }
}
