package com.acme.center.platform.shared.control.domain.model.valueobjects;

/**
 * Urgency levels for cryogenic quench mitigation jobs.
 *
 * @author u202116018
 */
public enum MitigationUrgency {
    LOW_BIAS,
    INTERMEDIATE,
    CRITICAL_QUENCH,
    CATASTROPHIC_VENT
}
