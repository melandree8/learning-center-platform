package com.acme.center.platform.shared.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.resources.WineOrderResource;

import java.time.format.DateTimeFormatter;

/**
 * Assembler that maps a wine order aggregate to its REST resource.
 *
 * @author u202116018
 */
public final class WineOrderResourceFromEntityAssembler {

    private static final DateTimeFormatter ORDERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private WineOrderResourceFromEntityAssembler() {
    }

    /**
     * Maps a domain wine order to a REST resource.
     *
     * @param entity domain aggregate
     * @return REST resource
     */
    public static WineOrderResource toResourceFromEntity(WineOrder entity) {
        return new WineOrderResource(
                entity.getId(),
                entity.getWineBatchId().wineBatchId(),
                entity.getSommelierNotes().value(),
                entity.getOrderPriority().name(),
                entity.getOrderedAt().value().format(ORDERED_AT_FORMATTER));
    }
}
