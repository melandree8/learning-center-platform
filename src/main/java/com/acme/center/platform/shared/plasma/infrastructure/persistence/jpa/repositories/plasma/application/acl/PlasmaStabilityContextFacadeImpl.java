package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.acl;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.queryservices.HtsMagnetNodeQueryService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetHtsMagnetNodeByIdQuery;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.valueobjects.MagneticStabilityStatus;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.acl.PlasmaStabilityContextFacade;
import org.springframework.stereotype.Service;

/**
 * Application-layer implementation of the Plasma Stability ACL facade.
 *
 * @author u202116018
 */
@Service
public class PlasmaStabilityContextFacadeImpl implements PlasmaStabilityContextFacade {

    private final HtsMagnetNodeQueryService htsMagnetNodeQueryService;

    public PlasmaStabilityContextFacadeImpl(HtsMagnetNodeQueryService htsMagnetNodeQueryService) {
        this.htsMagnetNodeQueryService = htsMagnetNodeQueryService;
    }

    @Override
    public boolean existsMagnetNodeById(Long magnetNodeId) {
        return htsMagnetNodeQueryService.handle(new GetHtsMagnetNodeByIdQuery(magnetNodeId)).isPresent();
    }

    @Override
    public String fetchMagneticStabilityStatusByMagnetNodeId(Long magnetNodeId) {
        return htsMagnetNodeQueryService.handle(new GetHtsMagnetNodeByIdQuery(magnetNodeId))
                .map(node -> node.calculateMagneticStabilityStatus().name())
                .orElse(MagneticStabilityStatus.QUENCH_RISK_DETECTED.name());
    }
}
