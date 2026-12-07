package com.acme.center.platform.shared.sales.application.internal.outboundservices.acl;

import com.apuwinery.platform.u202116018.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

/**
 * Anti-Corruption Layer used by Sales to communicate with the Winery bounded context.
 *
 * @author u202116018
 */
@Service
public class ExternalWineBatchService {

    private static final String READY_STATUS = "READY";

    private final WineryContextFacade wineryContextFacade;

    public ExternalWineBatchService(WineryContextFacade wineryContextFacade) {
        this.wineryContextFacade = wineryContextFacade;
    }

    /**
     * Checks whether a wine batch exists in Winery.
     *
     * @param wineBatchId wine batch identity
     * @return {@code true} when the batch exists
     */
    public boolean existsWineBatch(Long wineBatchId) {
        return wineryContextFacade.existsWineBatchById(wineBatchId);
    }

    /**
     * Checks whether a wine batch is ready for commercial allocation.
     *
     * @param wineBatchId wine batch identity
     * @return {@code true} when ripening status is READY
     */
    public boolean isWineBatchReady(Long wineBatchId) {
        var status = wineryContextFacade.fetchRipeningStatusByWineBatchId(wineBatchId);
        return READY_STATUS.equals(status);
    }
}
