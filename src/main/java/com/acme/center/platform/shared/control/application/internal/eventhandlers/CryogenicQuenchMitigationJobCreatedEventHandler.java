package com.acme.center.platform.shared.control.application.internal.eventhandlers;

import com.cfs.sparc.platform.u202116018.control.domain.model.events.CryogenicQuenchMitigationJobCreatedEvent;
import com.cfs.sparc.platform.u202116018.control.interfaces.events.QuenchMitigationTriggeredEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Translates the internal job-created domain event into the distributed QuenchMitigationTriggeredEvent.
 *
 * @author u202116018
 */
@Service("controlCryogenicQuenchMitigationJobCreatedEventHandler")
public class CryogenicQuenchMitigationJobCreatedEventHandler {

    private final ApplicationEventPublisher eventPublisher;

    public CryogenicQuenchMitigationJobCreatedEventHandler(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @EventListener
    public void on(CryogenicQuenchMitigationJobCreatedEvent event) {
        eventPublisher.publishEvent(new QuenchMitigationTriggeredEvent(
                event.magnetNodeId(),
                event.jobId(),
                event.mitigationUrgency(),
                event.triggeredAt()));
    }
}
