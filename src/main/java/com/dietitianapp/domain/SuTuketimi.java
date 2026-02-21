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
@Table(name = "su_tuketimleri")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Auditable("SuTuketimi")
public class SuTuketimi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "danisan_id", nullable = false)
    private Danisan danisan;

    @Column(nullable = false)
    private LocalDate tarih;

    @Column(nullable = false)
    private Integer miktar; // ml

    private LocalDateTime icmeZamani;

    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();

    @PrePersist
    protected void onCreate() {
        auditFields.initialize();
        if (icmeZamani == null) {
            icmeZamani = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        auditFields.update();
    }
}
