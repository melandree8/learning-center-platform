package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.assemblers;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.entities.WineOrderPersistenceEntity;

/**
 * Static assembler between wine order domain and persistence representations.
 *
 * @author u202116018
 */
public final class WineOrderPersistenceAssembler {

    private WineOrderPersistenceAssembler() {
    }

    /**
     * Maps a persistence entity to a domain aggregate.
     *
     * @param entity persistence entity
     * @return domain aggregate
     */
    public static WineOrder toDomainFromPersistence(WineOrderPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return WineOrder.reconstitute(
                entity.getId(),
                entity.getWineBatchId(),
                entity.getSommelierNotes(),
                entity.getOrderPriority(),
                entity.getOrderedAt());
    }

    /**
     * Maps a domain aggregate to a persistence entity.
     *
     * @param wineOrder domain aggregate
     * @return persistence entity
     */
    public static WineOrderPersistenceEntity toPersistenceFromDomain(WineOrder wineOrder) {
        if (wineOrder == null) {
            return null;
        }
        var entity = new WineOrderPersistenceEntity();
        entity.setId(wineOrder.getId());
        entity.setWineBatchId(wineOrder.getWineBatchId());
        entity.setSommelierNotes(wineOrder.getSommelierNotes());
        entity.setOrderPriority(wineOrder.getOrderPriority());
        entity.setOrderedAt(wineOrder.getOrderedAt());
        return entity;
    }
}
