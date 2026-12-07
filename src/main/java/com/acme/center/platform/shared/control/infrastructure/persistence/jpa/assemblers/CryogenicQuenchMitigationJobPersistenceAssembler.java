package com.acme.center.platform.shared.control.infrastructure.persistence.jpa.assemblers;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.infrastructure.persistence.jpa.entities.CryogenicQuenchMitigationJobPersistenceEntity;

/**
 * Static assembler between mitigation job domain and persistence representations.
 *
 * @author u202116018
 */
public final class CryogenicQuenchMitigationJobPersistenceAssembler {

    private CryogenicQuenchMitigationJobPersistenceAssembler() {
    }

    public static CryogenicQuenchMitigationJob toDomainFromPersistence(CryogenicQuenchMitigationJobPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return CryogenicQuenchMitigationJob.reconstitute(
                entity.getId(),
                entity.getMagnetNodeId(),
                entity.getHeliumInjectionScript(),
                entity.getMitigationUrgency(),
                entity.getTriggeredAt());
    }

    public static CryogenicQuenchMitigationJobPersistenceEntity toPersistenceFromDomain(CryogenicQuenchMitigationJob job) {
        if (job == null) {
            return null;
        }
        var entity = new CryogenicQuenchMitigationJobPersistenceEntity();
        entity.setId(job.getId());
        entity.setMagnetNodeId(job.getMagnetNodeId());
        entity.setHeliumInjectionScript(job.getHeliumInjectionScript());
        entity.setMitigationUrgency(job.getMitigationUrgency());
        entity.setTriggeredAt(job.getTriggeredAt());
        return entity;
    }
}
