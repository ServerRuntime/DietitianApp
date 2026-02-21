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
@Table(name = "tarifler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Tarif")
public class Tarif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false, length = 2000)
    private String aciklama;

    @Column(nullable = false, length = 5000)
    private String malzemeler; // JSON veya text formatında

    @Column(nullable = false, length = 10000)
    private String yapilis; // Yapılış adımları

    @Column(nullable = false)
    private Integer kisiSayisi; // Kaç kişilik

    @Column(nullable = false)
    private Integer hazirlikSuresi; // dakika

    @Column(nullable = false)
    private Integer pisirmeSuresi; // dakika

    @Column(nullable = false)
    private Double toplamKalori; // Porsiyon başına

    @Column(nullable = false)
    private Double toplamProtein; // Porsiyon başına

    @Column(nullable = false)
    private Double toplamKarbonhidrat; // Porsiyon başına

    @Column(nullable = false)
    private Double toplamYag; // Porsiyon başına

    private String kategori; // Örn: "Kahvaltı", "Ana Yemek", "Tatlı", vb.
    private String zorluk; // Kolay, Orta, Zor
    private String resimYolu; // Tarif resmi

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tarif_besinler",
            joinColumns = @JoinColumn(name = "tarif_id"),
            inverseJoinColumns = @JoinColumn(name = "besin_id")
    )
    private List<Besin> besinler = new ArrayList<>();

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
}
