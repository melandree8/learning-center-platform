package com.acme.center.platform.shared.sales.domain.repositories;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;

import java.util.Optional;

/**
 * Domain repository port for {@link WineOrder} aggregates.
 *
 * @author u202116018
 */
public interface WineOrderRepository {

    /**
     * Finds a wine order by identity.
     *
     * @param id wine order id
     * @return optional wine order
     */
    Optional<WineOrder> findById(Long id);

    /**
     * Persists a wine order aggregate.
     *
     * @param wineOrder aggregate to save
     * @return saved aggregate
     */
    WineOrder save(WineOrder wineOrder);
}
