package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.internal.eventhandlers;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.commandservices.HtsMagnetNodeCommandService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.SeedHtsMagnetNodesCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that seeds HTS magnet nodes when the application is ready.
 *
 * @author u202116018
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {

    private final HtsMagnetNodeCommandService htsMagnetNodeCommandService;

    public ApplicationReadyEventHandler(HtsMagnetNodeCommandService htsMagnetNodeCommandService) {
        this.htsMagnetNodeCommandService = htsMagnetNodeCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting HTS magnet node seeding for {} at {}", applicationName, currentTimestamp());
        htsMagnetNodeCommandService.handle(new SeedHtsMagnetNodesCommand());
        log.info("HTS magnet node seeding finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
