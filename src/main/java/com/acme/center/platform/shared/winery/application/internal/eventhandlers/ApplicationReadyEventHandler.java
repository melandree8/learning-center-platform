package com.acme.center.platform.shared.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202116018.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.SeedWineBatchesCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that seeds wine batches when the application is ready.
 *
 * @author u202116018
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {

    private final WineBatchCommandService wineBatchCommandService;

    public ApplicationReadyEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Handles Spring application-ready and triggers wine batch seeding.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting wine batch seeding verification for {} at {}", applicationName, currentTimestamp());
        wineBatchCommandService.handle(new SeedWineBatchesCommand());
        log.info("Wine batch seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
