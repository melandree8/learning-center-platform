package com.acme.center.platform.shared.sales.domain.model.commands;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Command to create a wine order.
 *
 * @param wineBatchId     associated wine batch id
 * @param sommelierNotes  reservation notes
 * @param orderPriority   order priority
 * @param orderedAt       order timestamp
 * @author u202116018
 */
public record CreateWineOrderCommand(
        Long wineBatchId,
        String sommelierNotes,
        OrderPriority orderPriority,
        LocalDateTime orderedAt) {
}
