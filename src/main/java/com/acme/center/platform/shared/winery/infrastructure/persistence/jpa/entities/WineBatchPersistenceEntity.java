package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BottleEstimate;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.converters.BatchCodePersistenceConverter;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.converters.BottleEstimatePersistenceConverter;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.embeddables.MetricsPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for wine batches.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "wine_batches")
public class WineBatchPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = BatchCodePersistenceConverter.class)
    @Column(name = "batch_code", nullable = false, unique = true, length = 20)
    private BatchCode batchCode;

    @Convert(converter = BottleEstimatePersistenceConverter.class)
    @Column(name = "bottle_estimate", nullable = false)
    private BottleEstimate bottleEstimate;

    @Embedded
    private MetricsPersistenceEmbeddable fermentationMetrics;

    @Column(name = "last_order_id")
    private Long lastOrderId;

    @Column(name = "critical_dispatch_active", nullable = false)
    private boolean criticalDispatchActive;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
