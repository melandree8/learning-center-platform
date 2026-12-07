package com.acme.center.platform.shared.control.infrastructure.persistence.jpa.repositories;

import com.cfs.sparc.platform.u202116018.control.infrastructure.persistence.jpa.entities.CryogenicQuenchMitigationJobPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for cryogenic quench mitigation job persistence entities.
 *
 * @author u202116018
 */
@Repository
public interface CryogenicQuenchMitigationJobPersistenceRepository
        extends JpaRepository<CryogenicQuenchMitigationJobPersistenceEntity, Long> {
}
