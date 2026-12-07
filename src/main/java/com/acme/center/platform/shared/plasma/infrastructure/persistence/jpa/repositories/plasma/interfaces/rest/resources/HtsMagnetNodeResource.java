package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.resources;

/**
 * REST resource representing an HTS magnet node without auditing attributes.
 *
 * @author u202116018
 */
public record HtsMagnetNodeResource(
        Long id,
        String cryoZoneSerialNumber,
        Integer coolingChannelCount,
        MagneticFieldTelemetryResource magneticFieldTelemetry,
        Long activeQuenchJobId,
        String magneticStabilityStatus) {
}
