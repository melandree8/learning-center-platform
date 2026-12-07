package com.acme.center.platform.shared.control.infrastructure.persistence.jpa.adapters;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.domain.repositories.CryogenicQuenchMitigationJobRepository;
import com.cfs.sparc.platform.u202116018.control.infrastructure.persistence.jpa.assemblers.CryogenicQuenchMitigationJobPersistenceAssembler;
import com.cfs.sparc.platform.u202116018.control.infrastructure.persistence.jpa.repositories.CryogenicQuenchMitigationJobPersistenceRepository;
import com.cfs.sparc.platform.u202116018.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the mitigation job domain port with Spring Data JPA.
 *
 * @author u202116018
 */
@Repository
public class CryogenicQuenchMitigationJobRepositoryImpl implements CryogenicQuenchMitigationJobRepository {

    private final CryogenicQuenchMitigationJobPersistenceRepository persistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public CryogenicQuenchMitigationJobRepositoryImpl(
            CryogenicQuenchMitigationJobPersistenceRepository persistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.persistenceRepository = persistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<CryogenicQuenchMitigationJob> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(CryogenicQuenchMitigationJobPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public CryogenicQuenchMitigationJob save(CryogenicQuenchMitigationJob job) {
        boolean isNew = job.getId() == null;
        var savedEntity = persistenceRepository.save(
                CryogenicQuenchMitigationJobPersistenceAssembler.toPersistenceFromDomain(job));
        var savedJob = CryogenicQuenchMitigationJobPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedJob.onCreated();
            domainEventPublisher.publishAndClearEvents(savedJob);
        }
        return savedJob;
    }
}
