package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.embeddables.MagneticFieldTelemetryPersistenceEmbeddable;
import com.cfs.sparc.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for HTS magnet nodes.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "hts_magnet_nodes")
public class HtsMagnetNodePersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "cryo_zone_serial_number", nullable = false, unique = true, length = 30)
    private String cryoZoneSerialNumber;

    @Column(name = "cooling_channel_count", nullable = false)
    private Integer coolingChannelCount;

    @Embedded
    private MagneticFieldTelemetryPersistenceEmbeddable magneticFieldTelemetry;

    @Column(name = "active_quench_job_id")
    private Long activeQuenchJobId;

    @Column(name = "confinement_blocked", nullable = false)
    private boolean confinementBlocked;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
