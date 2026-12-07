package com.acme.center.platform.shared.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202116018.sales.domain.model.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.resources.CreateWineOrderResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Assembler that maps a create-wine-order resource into a domain command.
 *
 * @author u202116018
 */
public final class CreateWineOrderCommandFromResourceAssembler {

    private static final DateTimeFormatter ORDERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CreateWineOrderCommandFromResourceAssembler() {
    }

    /**
     * Maps a REST resource to a create wine order command.
     *
     * @param resource request resource
     * @return domain command
     */
    public static CreateWineOrderCommand toCommandFromResource(CreateWineOrderResource resource) {
        return new CreateWineOrderCommand(
                resource.wineBatchId(),
                resource.sommelierNotes(),
                parseOrderPriority(resource.orderPriority()),
                parseOrderedAt(resource.orderedAt()));
    }

    private static OrderPriority parseOrderPriority(String orderPriority) {
        try {
            return OrderPriority.valueOf(orderPriority.trim().toUpperCase());
        } catch (Exception ex) {
            throw new IllegalArgumentException("validation.wine-order.priority.invalid");
        }
    }

    private static LocalDateTime parseOrderedAt(String orderedAt) {
        try {
            return LocalDateTime.parse(orderedAt, ORDERED_AT_FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("validation.wine-order.ordered-at.format");
        }
    }
}
