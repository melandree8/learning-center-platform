package com.acme.center.platform.shared.control.application.internal.outboundservices.acl;

import com.cfs.sparc.platform.u202116018.plasma.interfaces.acl.PlasmaStabilityContextFacade;
import org.springframework.stereotype.Service;

/**
 * Anti-Corruption Layer used by Control to communicate with the Plasma Stability context.
 *
 * @author u202116018
 */
@Service
public class ExternalMagnetNodeService {

    private static final String STABLE_STATUS = "STABLE";

    private final PlasmaStabilityContextFacade plasmaStabilityContextFacade;

    public ExternalMagnetNodeService(PlasmaStabilityContextFacade plasmaStabilityContextFacade) {
        this.plasmaStabilityContextFacade = plasmaStabilityContextFacade;
    }

    public boolean existsMagnetNode(Long magnetNodeId) {
        return plasmaStabilityContextFacade.existsMagnetNodeById(magnetNodeId);
    }

    public boolean isMagnetNodeStable(Long magnetNodeId) {
        return STABLE_STATUS.equals(plasmaStabilityContextFacade.fetchMagneticStabilityStatusByMagnetNodeId(magnetNodeId));
    }
}
