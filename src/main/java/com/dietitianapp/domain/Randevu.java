package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "randevular")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Randevu")
public class Randevu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private LocalDateTime randevuTarihi;

    @Column(nullable = false)
    private Integer sureDakika; // Örn: 30, 60

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RandevuDurumu durum;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RandevuTipi tip;

    private String notlar;
    private String takipNotlari;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (durum == null) {
            durum = RandevuDurumu.PLANLANDI;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    public enum RandevuDurumu {
        PLANLANDI, ONAYLANDI, TAMAMLANDI, IPTAL, GELMEDI
    }

    public enum RandevuTipi {
        ILK_MUSAYERE, TAKIP, KILO_KONTROLU, BESLENME_DANISMANLIGI
    }
}
