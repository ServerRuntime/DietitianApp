package com.dietitianapp.domain;

import io.commoncore.domain.BaseAuditFields;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "beslenme_plani_ogunler")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeslenmePlaniOgun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "beslenme_plani_id", nullable = false)
    private BeslenmePlani beslenmePlani;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ogun_id", nullable = false)
    private Ogun ogun;

    @Column(nullable = false)
    private Integer gunNumarasi; // Planın 1., 2., 3. günü...

    @Column(nullable = false)
    private Integer miktar; // Kaç porsiyon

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
