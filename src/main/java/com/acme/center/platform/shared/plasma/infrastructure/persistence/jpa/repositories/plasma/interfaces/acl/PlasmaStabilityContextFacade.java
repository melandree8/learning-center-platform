package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.acl;

/**
 * ACL facade that exposes Plasma Stability capabilities to other contexts.
 *
 * @author u202116018
 */
public interface PlasmaStabilityContextFacade {
    boolean existsMagnetNodeById(Long magnetNodeId);
    String fetchMagneticStabilityStatusByMagnetNodeId(Long magnetNodeId);
}
