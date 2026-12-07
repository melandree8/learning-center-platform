package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.repositories;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities.ProcessedMitigationLogPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for processed mitigation logs.
 *
 * @author u202116018
 */
@Repository
public interface ProcessedMitigationLogPersistenceRepository extends JpaRepository<ProcessedMitigationLogPersistenceEntity, Long> {
    boolean existsByJobId(Long jobId);
}
