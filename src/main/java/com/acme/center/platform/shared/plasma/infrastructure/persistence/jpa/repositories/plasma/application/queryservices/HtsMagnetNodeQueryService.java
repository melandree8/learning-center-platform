package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.queryservices;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetAllHtsMagnetNodesQuery;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetHtsMagnetNodeByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Application query contract for HTS magnet node use cases.
 *
 * @author u202116018
 */
public interface HtsMagnetNodeQueryService {
    List<HtsMagnetNode> handle(GetAllHtsMagnetNodesQuery query);
    Optional<HtsMagnetNode> handle(GetHtsMagnetNodeByIdQuery query);
}
