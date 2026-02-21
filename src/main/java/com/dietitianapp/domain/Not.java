package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notlar")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Not")
public class Not {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private String baslik;

    @Column(nullable = false, length = 5000)
    private String icerik;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotTipi tip;

    @Column(nullable = false)
    private LocalDateTime tarih;

    private Long randevuId; // İlgili randevu varsa

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (tarih == null) {
            tarih = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }

    public enum NotTipi {
        GENEL, RANDEVU_NOTU, TAKIP_NOTU, OZEL_NOT, DIGER
    }
}
