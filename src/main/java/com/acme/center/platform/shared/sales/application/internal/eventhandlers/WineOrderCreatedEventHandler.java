package com.acme.center.platform.shared.sales.application.internal.eventhandlers;

import com.apuwinery.platform.u202116018.sales.domain.model.events.WineOrderCreatedEvent;
import com.apuwinery.platform.u202116018.sales.interfaces.events.OrderPlacedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Translates the internal wine-order-created domain event into the distributed {@link OrderPlacedEvent}.
 *
 * @author u202116018
 */
@Service("salesWineOrderCreatedEventHandler")
public class WineOrderCreatedEventHandler {

    private final ApplicationEventPublisher eventPublisher;

    public WineOrderCreatedEventHandler(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Republishes an integration event for other bounded contexts.
     *
     * @param event internal domain event
     */
    @EventListener
    public void on(WineOrderCreatedEvent event) {
        eventPublisher.publishEvent(new OrderPlacedEvent(
                event.wineBatchId(),
                event.orderId(),
                event.orderPriority(),
                event.orderedAt()));
    }
}
