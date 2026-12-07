package com.acme.center.platform.shared.control.interfaces.rest.transform;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.resources.CryogenicQuenchMitigationJobResource;

import java.time.format.DateTimeFormatter;

/**
 * Assembler that maps a mitigation job aggregate to its REST resource.
 *
 * @author u202116018
 */
public final class CryogenicQuenchMitigationJobResourceFromEntityAssembler {

    private static final DateTimeFormatter TRIGGERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CryogenicQuenchMitigationJobResourceFromEntityAssembler() {
    }

    public static CryogenicQuenchMitigationJobResource toResourceFromEntity(CryogenicQuenchMitigationJob entity) {
        return new CryogenicQuenchMitigationJobResource(
                entity.getId(),
                entity.getMagnetNodeId(),
                entity.getHeliumInjectionScript(),
                entity.getMitigationUrgency().name(),
                entity.getTriggeredAt().format(TRIGGERED_AT_FORMATTER));
    }
}
