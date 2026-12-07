package com.acme.center.platform.shared.control.domain.model.events;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;

import java.time.LocalDateTime;

/**
 * Internal domain event raised when a mitigation job has been created and persisted.
 *
 * @author u202116018
 */
public record CryogenicQuenchMitigationJobCreatedEvent(
        Long jobId,
        Long magnetNodeId,
        MitigationUrgency mitigationUrgency,
        LocalDateTime triggeredAt) {

    public static CryogenicQuenchMitigationJobCreatedEvent from(CryogenicQuenchMitigationJob job) {
        return new CryogenicQuenchMitigationJobCreatedEvent(
                job.getId(),
                job.getMagnetNodeId(),
                job.getMitigationUrgency(),
                job.getTriggeredAt());
    }
}
