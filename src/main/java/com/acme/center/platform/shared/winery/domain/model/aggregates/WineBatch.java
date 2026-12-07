package com.acme.center.platform.shared.winery.domain.model.aggregates;

import com.apuwinery.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.apuwinery.platform.u202116018.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BottleEstimate;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.RipeningStatus;
import lombok.Getter;

import java.util.Objects;

/**
 * WineBatch aggregate root representing a monitored micro-lot of Andean wine.
 *
 * @author u202116018
 */
@Getter
public class WineBatch extends AbstractDomainAggregateRoot<WineBatch> {

    private static final double READY_PH_THRESHOLD = 3.65;

    private Long id;
    private BatchCode batchCode;
    private BottleEstimate bottleEstimate;
    private Metrics fermentationMetrics;
    private Long lastOrderId;
    private boolean criticalDispatchActive;
    private Long version;

    public WineBatch(BatchCode batchCode, BottleEstimate bottleEstimate, Metrics fermentationMetrics) {
        this.batchCode = Objects.requireNonNull(batchCode, "validation.wine-batch.batch-code.blank");
        this.bottleEstimate = Objects.requireNonNull(bottleEstimate, "validation.wine-batch.bottle-estimate.required");
        this.fermentationMetrics = Objects.requireNonNull(fermentationMetrics, "validation.wine-batch.metrics.required");
        this.lastOrderId = null;
        this.criticalDispatchActive = false;
    }

    public WineBatch(CreateWineBatchCommand command) {
        this(
                new BatchCode(command.batchCode()),
                new BottleEstimate(command.bottleEstimate()),
                new Metrics(command.phLevel(), command.sugarDensity()));
    }

    /**
     * Reconstitutes a wine batch from persistence state.
     */
    public static WineBatch reconstitute(
            Long id,
            BatchCode batchCode,
            BottleEstimate bottleEstimate,
            Metrics fermentationMetrics,
            Long lastOrderId,
            boolean criticalDispatchActive,
            Long version) {
        var wineBatch = new WineBatch(batchCode, bottleEstimate, fermentationMetrics);
        wineBatch.id = id;
        wineBatch.lastOrderId = lastOrderId;
        wineBatch.criticalDispatchActive = criticalDispatchActive;
        wineBatch.version = version;
        return wineBatch;
    }

    public boolean isReadyForBottling() {
        return !(lastOrderId != null && criticalDispatchActive);
    }

    public RipeningStatus calculateRipeningStatus() {
        if (fermentationMetrics.phLevel() <= READY_PH_THRESHOLD && isReadyForBottling()) {
            return RipeningStatus.READY;
        }
        return RipeningStatus.FERMENTING;
    }

    public void registerOrderPlacement(Long orderId, boolean criticalOrder) {
        if (orderId == null || orderId < 1) {
            throw new IllegalArgumentException("validation.wine-order.id.required");
        }
        if (Objects.equals(this.lastOrderId, orderId)) {
            return;
        }
        this.lastOrderId = orderId;
        this.criticalDispatchActive = criticalOrder;
    }

    public boolean hasAlreadyRegisteredOrder(Long orderId) {
        return Objects.equals(this.lastOrderId, orderId);
    }
}
