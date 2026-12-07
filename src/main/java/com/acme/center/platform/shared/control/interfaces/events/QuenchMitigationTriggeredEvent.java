package com.acme.center.platform.shared.control.interfaces.events;

import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;

import java.time.LocalDateTime;

/**
 * Distributed domain/integration event published when a quench mitigation job is triggered.
 *
 * @author u202116018
 */
public record QuenchMitigationTriggeredEvent(
        Long magnetNodeId,
        Long jobId,
        MitigationUrgency mitigationUrgency,
        LocalDateTime triggeredAt) {
}
