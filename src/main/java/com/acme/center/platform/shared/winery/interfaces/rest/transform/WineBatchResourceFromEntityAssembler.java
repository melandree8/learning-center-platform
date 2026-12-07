package com.acme.center.platform.shared.winery.interfaces.rest.transform;

import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.interfaces.rest.resources.MetricsResource;
import com.apuwinery.platform.u202116018.winery.interfaces.rest.resources.WineBatchResource;

/**
 * Assembler that maps a wine batch aggregate to its REST resource.
 *
 * @author u202116018
 */
public final class WineBatchResourceFromEntityAssembler {

    private WineBatchResourceFromEntityAssembler() {
    }

    /**
     * Maps a domain wine batch to a REST resource.
     *
     * @param entity domain aggregate
     * @return REST resource
     */
    public static WineBatchResource toResourceFromEntity(WineBatch entity) {
        return new WineBatchResource(
                entity.getId(),
                entity.getBatchCode().value(),
                entity.getBottleEstimate().value(),
                new MetricsResource(
                        entity.getFermentationMetrics().phLevel(),
                        entity.getFermentationMetrics().sugarDensity()),
                entity.getLastOrderId(),
                entity.calculateRipeningStatus().name());
    }
}
