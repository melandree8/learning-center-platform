package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.resources;

/**
 * REST resource representing magnetic field telemetry.
 *
 * @author u202116018
 */
public record MagneticFieldTelemetryResource(
        Double bXFlux,
        Double bYFlux,
        Double bZFlux,
        Double quenchSafetyMargin) {
}
