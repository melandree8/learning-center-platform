package com.acme.center.platform.shared.winery.application.acl;

import com.apuwinery.platform.u202116018.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.RipeningStatus;
import com.apuwinery.platform.u202116018.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

/**
 * Application-layer implementation of the Winery ACL facade.
 *
 * @author u202116018
 */
@Service
public class WineryContextFacadeImpl implements WineryContextFacade {

    private final WineBatchQueryService wineBatchQueryService;

    public WineryContextFacadeImpl(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    @Override
    public boolean existsWineBatchById(Long wineBatchId) {
        return wineBatchQueryService.handle(new GetWineBatchByIdQuery(wineBatchId)).isPresent();
    }

    @Override
    public String fetchRipeningStatusByWineBatchId(Long wineBatchId) {
        return wineBatchQueryService.handle(new GetWineBatchByIdQuery(wineBatchId))
                .map(batch -> batch.calculateRipeningStatus().name())
                .orElse(RipeningStatus.FERMENTING.name());
    }
}
