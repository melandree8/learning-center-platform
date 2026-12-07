package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands;

import java.time.LocalDateTime;

/**
 * Command used by the plasma event handler to update a magnet node after mitigation is triggered.
 *
 * @author u202116018
 */
public record RegisterMitigationOnMagnetNodeCommand(
        Long magnetNodeId,
        Long jobId,
        boolean confinementBlocking,
        LocalDateTime triggeredAt) {
}
