package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.assemblers;

import com.apuwinery.platform.u202116018.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.embeddables.MetricsPersistenceEmbeddable;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;

/**
 * Static assembler between wine batch domain and persistence representations.
 *
 * @author u202116018
 */
public final class WineBatchPersistenceAssembler {

    private WineBatchPersistenceAssembler() {
    }

    /**
     * Maps a persistence entity to a domain aggregate.
     *
     * @param entity persistence entity
     * @return domain aggregate
     */
    public static WineBatch toDomainFromPersistence(WineBatchPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        return WineBatch.reconstitute(
                entity.getId(),
                entity.getBatchCode(),
                entity.getBottleEstimate(),
                toDomainMetrics(entity.getFermentationMetrics()),
                entity.getLastOrderId(),
                entity.isCriticalDispatchActive(),
                entity.getVersion());
    }

    /**
     * Maps a domain aggregate to a persistence entity.
     *
     * @param wineBatch domain aggregate
     * @return persistence entity
     */
    public static WineBatchPersistenceEntity toPersistenceFromDomain(WineBatch wineBatch) {
        if (wineBatch == null) {
            return null;
        }
        var entity = new WineBatchPersistenceEntity();
        entity.setId(wineBatch.getId());
        entity.setBatchCode(wineBatch.getBatchCode());
        entity.setBottleEstimate(wineBatch.getBottleEstimate());
        entity.setFermentationMetrics(toPersistenceMetrics(wineBatch.getFermentationMetrics()));
        entity.setLastOrderId(wineBatch.getLastOrderId());
        entity.setCriticalDispatchActive(wineBatch.isCriticalDispatchActive());
        entity.setVersion(wineBatch.getVersion());
        return entity;
    }

    private static Metrics toDomainMetrics(MetricsPersistenceEmbeddable value) {
        return value == null ? null : new Metrics(value.getPhLevel(), value.getSugarDensity());
    }

    private static MetricsPersistenceEmbeddable toPersistenceMetrics(Metrics value) {
        return value == null ? null : new MetricsPersistenceEmbeddable(value.phLevel(), value.sugarDensity());
    }
}
