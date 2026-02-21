package com.dietitianapp.domain;

import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "egzersiz_plani_detaylar")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EgzersizPlaniDetay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "egzersiz_plani_id", nullable = false)
    private EgzersizPlani egzersizPlani;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "egzersiz_id", nullable = false)
    private Egzersiz egzersiz;

    @Column(nullable = false)
    private Integer gunNumarasi; // Planın kaçıncı günü

    @Column(nullable = false)
    private Integer setSayisi; // Kaç set

    @Column(nullable = false)
    private Integer tekrarSayisi; // Her sette kaç tekrar

    @Column(nullable = false)
    private Integer sureDakika; // Süre (dakika)

    @Column(nullable = false)
    private Double tahminiKalori; // Yakılan kalori

    private String notlar;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        hesaplaKalori();
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
        hesaplaKalori();
    }

    private void hesaplaKalori() {
        if (egzersiz != null && sureDakika != null) {
            tahminiKalori = egzersiz.getDakikaBasinaKalori() * sureDakika;
        }
    }
}
