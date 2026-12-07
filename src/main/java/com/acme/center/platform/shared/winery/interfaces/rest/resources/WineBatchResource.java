package com.acme.center.platform.shared.winery.interfaces.rest.resources;

/**
 * REST resource representing a wine batch without auditing attributes.
 *
 * @param id                   wine batch identity
 * @param batchCode            unique batch code
 * @param bottleEstimate       estimated bottle count
 * @param fermentationMetrics  fermentation metrics
 * @param lastOrderId          last processed order id
 * @param ripeningStatus       calculated ripening status
 * @author u202116018
 */
public record WineBatchResource(
        Long id,
        String batchCode,
        Integer bottleEstimate,
        MetricsResource fermentationMetrics,
        Long lastOrderId,
        String ripeningStatus) {
}
