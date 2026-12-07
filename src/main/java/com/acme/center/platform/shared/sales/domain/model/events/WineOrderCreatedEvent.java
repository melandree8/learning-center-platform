package com.acme.center.platform.shared.sales.domain.model.events;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Internal domain event raised when a wine order has been created and persisted.
 *
 * @param orderId       created order identity
 * @param wineBatchId   associated wine batch identity
 * @param orderPriority order priority
 * @param orderedAt     order timestamp
 * @author u202116018
 */
public record WineOrderCreatedEvent(
        Long orderId,
        Long wineBatchId,
        OrderPriority orderPriority,
        LocalDateTime orderedAt) {

    /**
     * Creates an event from a wine order aggregate.
     *
     * @param wineOrder created wine order
     * @return domain event
     */
    public static WineOrderCreatedEvent from(WineOrder wineOrder) {
        return new WineOrderCreatedEvent(
                wineOrder.getId(),
                wineOrder.getWineBatchId().wineBatchId(),
                wineOrder.getOrderPriority(),
                wineOrder.getOrderedAt().value());
    }
}
