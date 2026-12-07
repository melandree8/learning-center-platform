package com.acme.center.platform.shared.control.domain.model.commands;

import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;

import java.time.LocalDateTime;

/**
 * Command to create a cryogenic quench mitigation job.
 *
 * @author u202116018
 */
public record CreateCryogenicQuenchMitigationJobCommand(
        Long magnetNodeId,
        String heliumInjectionScript,
        MitigationUrgency mitigationUrgency,
        LocalDateTime triggeredAt) {
}
