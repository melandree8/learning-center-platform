package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.valueobjects;

/**
 * Calculated magnetic stability status of an HTS magnet node. Not persisted.
 *
 * @author u202116018
 */
public enum MagneticStabilityStatus {
    STABLE,
    QUENCH_RISK_DETECTED
}
