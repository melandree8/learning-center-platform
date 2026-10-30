package com.acme.center.platform.profiles.application.commandservices;

import com.acme.center.platform.profiles.domain.model.aggregates.Profile;
import com.acme.center.platform.profiles.domain.model.commands.CreateProfileCommand;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;

/**
 * Profile Command Service
 */
public interface ProfileCommandService {
    Result<Profile, ApplicationError> handle(CreateProfileCommand command);
}