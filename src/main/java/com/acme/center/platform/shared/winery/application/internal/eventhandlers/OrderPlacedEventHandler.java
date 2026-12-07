package com.acme.center.platform.shared.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202116018.sales.interfaces.events.OrderPlacedEvent;
import com.apuwinery.platform.u202116018.shared.application.result.Result;
import com.apuwinery.platform.u202116018.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.RegisterOrderOnWineBatchCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Winery event handler for {@link OrderPlacedEvent}.
 *
 * <p>Guarantees idempotent consumption, transactional atomicity and optimistic locking
 * while updating {@code lastOrderId} on the affected wine batch.</p>
 *
 * @author u202116018
 */
@Service("wineryOrderPlacedEventHandler")
@Slf4j
public class OrderPlacedEventHandler {

    private final WineBatchCommandService wineBatchCommandService;

    public OrderPlacedEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Consumes an order-placed integration event and updates the wine batch state.
     *
     * @param event published order placed event
     */
    @EventListener
    @Transactional
    public void on(OrderPlacedEvent event) {
        var command = new RegisterOrderOnWineBatchCommand(
                event.wineBatchId(),
                event.orderId(),
                event.orderPriority() == OrderPriority.CRITICAL,
                event.orderedAt());
        var result = wineBatchCommandService.handle(command);
        if (result instanceof Result.Failure(var error)) {
            log.warn("Failed to register order {} on wine batch {}: {}",
                    event.orderId(), event.wineBatchId(), error.message());
        }
    }
}
