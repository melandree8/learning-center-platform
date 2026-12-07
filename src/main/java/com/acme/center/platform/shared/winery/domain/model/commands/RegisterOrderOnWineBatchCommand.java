package com.acme.center.platform.shared.winery.domain.model.commands;

import java.time.LocalDateTime;

/**
 * Command used by the winery event handler to update a batch after an order is placed.
 *
 * @param wineBatchId   affected wine batch id
 * @param orderId       placed order id
 * @param criticalOrder whether the order priority is CRITICAL
 * @param orderedAt     order timestamp
 * @author u202116018
 */
public record RegisterOrderOnWineBatchCommand(
        Long wineBatchId,
        Long orderId,
        boolean criticalOrder,
        LocalDateTime orderedAt) {
}
