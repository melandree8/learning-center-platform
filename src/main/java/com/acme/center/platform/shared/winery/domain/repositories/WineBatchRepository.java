package com.acme.center.platform.shared.winery.domain.repositories;

import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository port for {@link WineBatch} aggregates.
 *
 * @author u202116018
 */
public interface WineBatchRepository {

    /**
     * Finds a wine batch by identity.
     *
     * @param id wine batch id
     * @return optional wine batch
     */
    Optional<WineBatch> findById(Long id);

    /**
     * Finds all wine batches.
     *
     * @return list of wine batches
     */
    List<WineBatch> findAll();

    /**
     * Persists a wine batch aggregate.
     *
     * @param wineBatch aggregate to save
     * @return saved aggregate
     */
    WineBatch save(WineBatch wineBatch);

    /**
     * Checks whether any wine batch exists.
     *
     * @return {@code true} when at least one batch exists
     */
    boolean existsAny();

    /**
     * Checks whether a batch code is already registered.
     *
     * @param batchCode batch code value object
     * @return {@code true} when the code exists
     */
    boolean existsByBatchCode(BatchCode batchCode);
}
