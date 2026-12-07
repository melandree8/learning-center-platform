package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories;

/**
 * Domain port for the ProcessedMitigationLog physical control table.
 *
 * @author u202116018
 */
public interface ProcessedMitigationLogRepository {
    boolean existsByJobId(Long jobId);
    void registerProcessedJob(Long jobId, Long magnetNodeId);
}
