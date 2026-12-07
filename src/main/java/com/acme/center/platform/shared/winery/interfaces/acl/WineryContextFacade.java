package com.acme.center.platform.shared.winery.interfaces.acl;

/**
 * ACL facade that exposes Winery bounded context capabilities to other contexts.
 *
 * @author u202116018
 */
public interface WineryContextFacade {

    /**
     * Checks whether a wine batch exists.
     *
     * @param wineBatchId wine batch identity
     * @return {@code true} when the batch exists
     */
    boolean existsWineBatchById(Long wineBatchId);

    /**
     * Fetches the calculated ripening status for a wine batch.
     *
     * @param wineBatchId wine batch identity
     * @return ripening status name, or FERMENTING when missing
     */
    String fetchRipeningStatusByWineBatchId(Long wineBatchId);
}
