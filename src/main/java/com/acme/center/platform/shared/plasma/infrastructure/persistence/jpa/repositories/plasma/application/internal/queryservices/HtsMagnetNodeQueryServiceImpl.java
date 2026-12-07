package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.internal.queryservices;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.queryservices.HtsMagnetNodeQueryService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetAllHtsMagnetNodesQuery;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetHtsMagnetNodeByIdQuery;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories.HtsMagnetNodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that executes HTS magnet node queries.
 *
 * @author u202116018
 */
@Service
public class HtsMagnetNodeQueryServiceImpl implements HtsMagnetNodeQueryService {

    private final HtsMagnetNodeRepository htsMagnetNodeRepository;

    public HtsMagnetNodeQueryServiceImpl(HtsMagnetNodeRepository htsMagnetNodeRepository) {
        this.htsMagnetNodeRepository = htsMagnetNodeRepository;
    }

    @Override
    public List<HtsMagnetNode> handle(GetAllHtsMagnetNodesQuery query) {
        return htsMagnetNodeRepository.findAll();
    }

    @Override
    public Optional<HtsMagnetNode> handle(GetHtsMagnetNodeByIdQuery query) {
        return htsMagnetNodeRepository.findById(query.magnetNodeId());
    }
}
