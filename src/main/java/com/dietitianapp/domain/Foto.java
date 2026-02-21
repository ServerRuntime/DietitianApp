package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "fotolar")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Foto")
public class Foto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private String dosyaYolu; // Dosya yolu veya URL

    @Column(nullable = false)
    private LocalDate cekimTarihi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FotoTipi tip;

    @Column(length = 1000)
    private String aciklama;

    private Double kilo; // Foto çekildiğindeki kilo
    private Double belCevresi; // Foto çekildiğindeki bel çevresi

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

    public enum FotoTipi {
        ONCEKI, SONRAKI, YAN_PROFIL, ON_PROFIL, ARKA_PROFIL, DIGER
    }
}
