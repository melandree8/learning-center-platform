package com.acme.center.platform.shared.sales.interfaces.events;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Distributed domain/integration event published when a wine order is placed.
 *
 * @param wineBatchId   associated wine batch identity
 * @param orderId       created order identity
 * @param orderPriority order priority
 * @param orderedAt     order timestamp
 * @author u202116018
 */
public record OrderPlacedEvent(
        Long wineBatchId,
        Long orderId,
        OrderPriority orderPriority,
        LocalDateTime orderedAt) {
}
