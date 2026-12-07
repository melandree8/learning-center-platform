package com.acme.center.platform.shared.sales.domain.model.valueobjects;

/**
 * WineBatchId value object.
 *
 * <p>Represents a reference to a wine batch identity from the sales bounded context.</p>
 *
 * @param wineBatchId wine batch identity
 * @author u202116018
 */
public record WineBatchId(Long wineBatchId) {

    public WineBatchId {
        if (wineBatchId == null || wineBatchId < 1) {
            throw new IllegalArgumentException("validation.wine-order.wine-batch-id.required");
        }
    }

    /**
     * Returns the raw wine batch identity.
     *
     * @return wine batch id
     */
    public Long getWineBatchId() {
        return wineBatchId;
    }
}
