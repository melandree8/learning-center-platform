package com.acme.center.platform.learning.application.commandservices;

import com.acme.center.platform.learning.domain.model.commands.CompleteTutorialForEnrollmentCommand;

import com.acme.center.platform.learning.domain.model.commands.CancelEnrollmentCommand;
import com.acme.center.platform.learning.domain.model.commands.RejectEnrollmentCommand;

import com.acme.center.platform.learning.domain.model.commands.ConfirmEnrollmentCommand;
import com.acme.center.platform.learning.domain.model.commands.RequestEnrollmentCommand;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;

/**
 * Application service contract for enrollment lifecycle commands.
 */
public interface EnrollmentCommandService {
    Result<Long, ApplicationError> handle(RequestEnrollmentCommand command);

    Result<Long, ApplicationError> handle(ConfirmEnrollmentCommand command);
    Result<Long, ApplicationError> handle(RejectEnrollmentCommand command);
    Result<Long, ApplicationError> handle(CancelEnrollmentCommand command);
    Result<Long, ApplicationError> handle(CompleteTutorialForEnrollmentCommand command);
}
