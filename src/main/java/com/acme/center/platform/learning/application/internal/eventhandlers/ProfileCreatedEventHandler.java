package com.acme.center.platform.learning.application.internal.eventhandlers;

import com.acme.center.platform.learning.application.commandservices.StudentCommandService;
import com.acme.center.platform.learning.domain.model.commands.CreateStudentByProfileIdCommand;
import com.acme.center.platform.profiles.interfaces.events.ProfileCreatedIntegrationEvent;
import com.acme.center.platform.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Application-layer event handler for {@link ProfileCreatedIntegrationEvent}.
 *
 * <p>When a new profile is created in the {@code profiles} bounded context, this handler
 * automatically provisions a corresponding {@code Student} record in {@code learning}.</p>
 */
@Service("learningProfileCreatedEventHandler")
@Slf4j
public class ProfileCreatedEventHandler {
    private final StudentCommandService studentCommandService;

    public ProfileCreatedEventHandler(StudentCommandService studentCommandService) {
        this.studentCommandService = studentCommandService;
    }

    @EventListener
    public void on(ProfileCreatedIntegrationEvent event) {
        var command = new CreateStudentByProfileIdCommand(event.profileId());
        var result = studentCommandService.handle(command);

        if (result instanceof Result.Failure(var error)) {
            log.warn("Failed to create student for profile {}: {}", event.profileId(), error.message());
        }
    }
}