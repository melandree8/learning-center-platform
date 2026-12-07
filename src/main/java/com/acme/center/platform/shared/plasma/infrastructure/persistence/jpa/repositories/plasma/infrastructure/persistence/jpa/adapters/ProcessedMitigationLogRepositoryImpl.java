package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.adapters;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories.ProcessedMitigationLogRepository;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities.ProcessedMitigationLogPersistenceEntity;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.repositories.ProcessedMitigationLogPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * Repository adapter for the ProcessedMitigationLog control table.
 *
 * @author u202116018
 */
@Repository
public class ProcessedMitigationLogRepositoryImpl implements ProcessedMitigationLogRepository {

    private final ProcessedMitigationLogPersistenceRepository processedMitigationLogPersistenceRepository;

    public ProcessedMitigationLogRepositoryImpl(
            ProcessedMitigationLogPersistenceRepository processedMitigationLogPersistenceRepository) {
        this.processedMitigationLogPersistenceRepository = processedMitigationLogPersistenceRepository;
    }

    @Override
    public boolean existsByJobId(Long jobId) {
        return processedMitigationLogPersistenceRepository.existsByJobId(jobId);
    }

    @Override
    public void registerProcessedJob(Long jobId, Long magnetNodeId) {
        processedMitigationLogPersistenceRepository.save(
                new ProcessedMitigationLogPersistenceEntity(jobId, magnetNodeId, LocalDateTime.now()));
    }
}
