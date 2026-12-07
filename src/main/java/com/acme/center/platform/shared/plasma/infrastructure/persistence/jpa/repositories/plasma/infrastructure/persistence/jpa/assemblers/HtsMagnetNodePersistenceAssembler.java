package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.assemblers;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.embeddables.MagneticFieldTelemetryPersistenceEmbeddable;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities.HtsMagnetNodePersistenceEntity;
import com.cfs.sparc.platform.u202116018.shared.domain.model.valueobjects.MagneticFieldTelemetry;

/**
 * Static assembler between HTS magnet node domain and persistence representations.
 *
 * @author u202116018
 */
public final class HtsMagnetNodePersistenceAssembler {

    private HtsMagnetNodePersistenceAssembler() {
    }

    public static HtsMagnetNode toDomainFromPersistence(HtsMagnetNodePersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return HtsMagnetNode.reconstitute(
                entity.getId(),
                entity.getCryoZoneSerialNumber(),
                entity.getCoolingChannelCount(),
                toDomainTelemetry(entity.getMagneticFieldTelemetry()),
                entity.getActiveQuenchJobId(),
                entity.isConfinementBlocked(),
                entity.getVersion());
    }

    public static HtsMagnetNodePersistenceEntity toPersistenceFromDomain(HtsMagnetNode magnetNode) {
        if (magnetNode == null) {
            return null;
        }
        var entity = new HtsMagnetNodePersistenceEntity();
        entity.setId(magnetNode.getId());
        entity.setCryoZoneSerialNumber(magnetNode.getCryoZoneSerialNumber());
        entity.setCoolingChannelCount(magnetNode.getCoolingChannelCount());
        entity.setMagneticFieldTelemetry(toPersistenceTelemetry(magnetNode.getMagneticFieldTelemetry()));
        entity.setActiveQuenchJobId(magnetNode.getActiveQuenchJobId());
        entity.setConfinementBlocked(magnetNode.isConfinementBlocked());
        entity.setVersion(magnetNode.getVersion());
        return entity;
    }

    private static MagneticFieldTelemetry toDomainTelemetry(MagneticFieldTelemetryPersistenceEmbeddable value) {
        return value == null ? null : new MagneticFieldTelemetry(
                value.getBXFlux(), value.getBYFlux(), value.getBZFlux(), value.getQuenchSafetyMargin());
    }

    private static MagneticFieldTelemetryPersistenceEmbeddable toPersistenceTelemetry(MagneticFieldTelemetry value) {
        return value == null ? null : new MagneticFieldTelemetryPersistenceEmbeddable(
                value.bXFlux(), value.bYFlux(), value.bZFlux(), value.quenchSafetyMargin());
    }
}
