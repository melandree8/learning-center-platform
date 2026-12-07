package com.acme.center.platform.shared.winery.application.queryservices;

import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetWineBatchByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Application query contract for wine batch use cases.
 *
 * @author u202116018
 */
public interface WineBatchQueryService {

    /**
     * Handles retrieval of all wine batches.
     *
     * @param query get-all query
     * @return list of wine batches
     */
    List<WineBatch> handle(GetAllWineBatchesQuery query);

    /**
     * Handles retrieval of a wine batch by id.
     *
     * @param query get-by-id query
     * @return optional wine batch
     */
    Optional<WineBatch> handle(GetWineBatchByIdQuery query);
}
