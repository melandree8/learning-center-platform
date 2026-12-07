package com.acme.center.platform.shared.sales.domain.model.aggregates;

import com.apuwinery.platform.u202116018.sales.domain.model.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202116018.sales.domain.model.events.WineOrderCreatedEvent;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderedAt;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.util.Objects;

/**
 * WineOrder aggregate root representing an exclusive bottle allocation request.
 *
 * @author u202116018
 */
@Getter
public class WineOrder extends AbstractDomainAggregateRoot<WineOrder> {

    private Long id;
    private WineBatchId wineBatchId;
    private SommelierNotes sommelierNotes;
    private OrderPriority orderPriority;
    private OrderedAt orderedAt;

    public WineOrder(
            WineBatchId wineBatchId,
            SommelierNotes sommelierNotes,
            OrderPriority orderPriority,
            OrderedAt orderedAt) {
        this.wineBatchId = Objects.requireNonNull(wineBatchId, "validation.wine-order.wine-batch-id.required");
        this.sommelierNotes = Objects.requireNonNull(sommelierNotes, "validation.wine-order.sommelier-notes.blank");
        this.orderPriority = Objects.requireNonNull(orderPriority, "validation.wine-order.priority.required");
        this.orderedAt = Objects.requireNonNull(orderedAt, "validation.wine-order.ordered-at.required");
    }

    public WineOrder(CreateWineOrderCommand command) {
        this(
                new WineBatchId(command.wineBatchId()),
                new SommelierNotes(command.sommelierNotes()),
                command.orderPriority(),
                new OrderedAt(command.orderedAt()));
    }

    /**
     * Reconstitutes a wine order from persistence state.
     */
    public static WineOrder reconstitute(
            Long id,
            WineBatchId wineBatchId,
            SommelierNotes sommelierNotes,
            OrderPriority orderPriority,
            OrderedAt orderedAt) {
        var wineOrder = new WineOrder(wineBatchId, sommelierNotes, orderPriority, orderedAt);
        wineOrder.id = id;
        return wineOrder;
    }

    public void onCreated() {
        registerDomainEvent(WineOrderCreatedEvent.from(this));
    }
}
