package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository port for HtsMagnetNode aggregates.
 *
 * @author u202116018
 */
public interface HtsMagnetNodeRepository {
    Optional<HtsMagnetNode> findById(Long id);
    List<HtsMagnetNode> findAll();
    HtsMagnetNode save(HtsMagnetNode magnetNode);
    boolean existsAny();
    boolean existsByCryoZoneSerialNumber(String cryoZoneSerialNumber);
}
