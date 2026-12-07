package com.acme.center.platform.shared.control.infrastructure.persistence.jpa.entities;

import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;
import com.cfs.sparc.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for cryogenic quench mitigation jobs.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cryogenic_quench_mitigation_jobs")
public class CryogenicQuenchMitigationJobPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "magnet_node_id", nullable = false)
    private Long magnetNodeId;

    @Lob
    @Column(name = "helium_injection_script", nullable = false, columnDefinition = "TEXT")
    private String heliumInjectionScript;

    @Enumerated(EnumType.STRING)
    @Column(name = "mitigation_urgency", nullable = false, length = 40)
    private MitigationUrgency mitigationUrgency;

    @Column(name = "triggered_at", nullable = false)
    private LocalDateTime triggeredAt;
}
