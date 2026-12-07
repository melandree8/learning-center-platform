package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.internal.eventhandlers;

import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;
import com.cfs.sparc.platform.u202116018.control.interfaces.events.QuenchMitigationTriggeredEvent;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.commandservices.HtsMagnetNodeCommandService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.RegisterMitigationOnMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Asynchronous plasma event handler for QuenchMitigationTriggeredEvent.
 *
 * <p>Ensures idempotent consumption through ProcessedMitigationLog, SERIALIZABLE isolation,
 * optimistic locking and activeQuenchJobId updates.</p>
 *
 * @author u202116018
 */
@Service("plasmaQuenchMitigationTriggeredEventHandler")
@Slf4j
public class QuenchMitigationTriggeredEventHandler {

    private final HtsMagnetNodeCommandService htsMagnetNodeCommandService;

    public QuenchMitigationTriggeredEventHandler(HtsMagnetNodeCommandService htsMagnetNodeCommandService) {
        this.htsMagnetNodeCommandService = htsMagnetNodeCommandService;
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(isolation = org.springframework.transaction.annotation.Isolation.SERIALIZABLE)
    public void on(QuenchMitigationTriggeredEvent event) {
        boolean confinementBlocking = event.mitigationUrgency() == MitigationUrgency.CRITICAL_QUENCH
                || event.mitigationUrgency() == MitigationUrgency.CATASTROPHIC_VENT;
        var command = new RegisterMitigationOnMagnetNodeCommand(
                event.magnetNodeId(),
                event.jobId(),
                confinementBlocking,
                event.triggeredAt());
        var result = htsMagnetNodeCommandService.handle(command);
        if (result instanceof Result.Failure(var error)) {
            log.warn("Failed to register mitigation job {} on magnet node {}: {}",
                    event.jobId(), event.magnetNodeId(), error.message());
        }
    }
}
