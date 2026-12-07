package com.acme.center.platform.shared.control.domain.repositories;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;

import java.util.Optional;

/**
 * Domain repository port for CryogenicQuenchMitigationJob aggregates.
 *
 * @author u202116018
 */
public interface CryogenicQuenchMitigationJobRepository {
    Optional<CryogenicQuenchMitigationJob> findById(Long id);
    CryogenicQuenchMitigationJob save(CryogenicQuenchMitigationJob job);
}
