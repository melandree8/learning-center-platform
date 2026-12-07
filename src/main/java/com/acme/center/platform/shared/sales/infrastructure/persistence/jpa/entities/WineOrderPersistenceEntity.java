package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderedAt;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.converters.OrderedAtPersistenceConverter;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.converters.SommelierNotesPersistenceConverter;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.converters.WineBatchIdPersistenceConverter;
import com.apuwinery.platform.u202116018.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for wine orders.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "wine_orders")
public class WineOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = WineBatchIdPersistenceConverter.class)
    @Column(name = "wine_batch_id", nullable = false)
    private WineBatchId wineBatchId;

    @Convert(converter = SommelierNotesPersistenceConverter.class)
    @Column(name = "sommelier_notes", nullable = false, length = 500)
    private SommelierNotes sommelierNotes;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_priority", nullable = false, length = 20)
    private OrderPriority orderPriority;

    @Convert(converter = OrderedAtPersistenceConverter.class)
    @Column(name = "ordered_at", nullable = false)
    private OrderedAt orderedAt;
}
