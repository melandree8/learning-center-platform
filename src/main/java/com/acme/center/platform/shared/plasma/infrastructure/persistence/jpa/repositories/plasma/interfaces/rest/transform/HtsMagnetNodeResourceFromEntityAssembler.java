package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.transform;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.resources.HtsMagnetNodeResource;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.resources.MagneticFieldTelemetryResource;

/**
 * Assembler that maps an HTS magnet node aggregate to its REST resource.
 *
 * @author u202116018
 */
public final class HtsMagnetNodeResourceFromEntityAssembler {

    private HtsMagnetNodeResourceFromEntityAssembler() {
    }

    public static HtsMagnetNodeResource toResourceFromEntity(HtsMagnetNode entity) {
        return new HtsMagnetNodeResource(
                entity.getId(),
                entity.getCryoZoneSerialNumber(),
                entity.getCoolingChannelCount(),
                new MagneticFieldTelemetryResource(
                        entity.getMagneticFieldTelemetry().bXFlux(),
                        entity.getMagneticFieldTelemetry().bYFlux(),
                        entity.getMagneticFieldTelemetry().bZFlux(),
                        entity.getMagneticFieldTelemetry().quenchSafetyMargin()),
                entity.getActiveQuenchJobId(),
                entity.calculateMagneticStabilityStatus().name());
    }
}
