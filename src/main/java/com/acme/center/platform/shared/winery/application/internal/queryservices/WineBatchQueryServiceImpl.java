package com.acme.center.platform.shared.winery.application.internal.queryservices;

import com.apuwinery.platform.u202116018.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202116018.winery.domain.repositories.WineBatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that executes wine batch queries.
 *
 * @author u202116018
 */
@Service
public class WineBatchQueryServiceImpl implements WineBatchQueryService {

    private final WineBatchRepository wineBatchRepository;

    public WineBatchQueryServiceImpl(WineBatchRepository wineBatchRepository) {
        this.wineBatchRepository = wineBatchRepository;
    }

    @Override
    public List<WineBatch> handle(GetAllWineBatchesQuery query) {
        return wineBatchRepository.findAll();
    }

    @Override
    public Optional<WineBatch> handle(GetWineBatchByIdQuery query) {
        return wineBatchRepository.findById(query.wineBatchId());
    }
}
