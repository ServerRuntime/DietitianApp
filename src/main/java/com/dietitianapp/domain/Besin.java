package com.dietitianapp.domain;

import io.commoncore.audit.Auditable;
import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "besinler")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("Besin")
public class Besin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String ad;

    @Column(nullable = false)
    private Double kalori; // 100g başına

    @Column(nullable = false)
    private Double protein; // 100g başına gram

    @Column(nullable = false)
    private Double karbonhidrat; // 100g başına gram

    @Column(nullable = false)
    private Double yag; // 100g başına gram

    private Double lif; // 100g başına gram
    private Double seker; // 100g başına gram
    private Double sodyum; // 100g başına mg

    private String aciklama;
    private String kategori; // Örn: "Sebzeler", "Meyveler", "Proteinler", vb.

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
