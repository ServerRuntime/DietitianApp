package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "egzersizler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Egzersiz")
public class Egzersiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String ad;

    @Column(nullable = false, length = 2000)
    private String aciklama;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EgzersizTipi tip;

    @Column(nullable = false)
    private String kasGrubu; // Örn: "Göğüs", "Bacak", "Kol", vb.

    @Column(nullable = false)
    private Double dakikaBasinaKalori; // Yakılan kalori (dakika başına)

    private String zorluk; // Kolay, Orta, Zor
    private String kategori; // Kardiyovasküler, Kuvvet, Esneklik, vb.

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

    public enum EgzersizTipi {
        KARDIOVASKULER, KUVVET, ESNEKLIK, DENGELI, DIGER
    }
}
