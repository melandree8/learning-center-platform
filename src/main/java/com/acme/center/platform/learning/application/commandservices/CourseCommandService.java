package com.acme.center.platform.learning.application.commandservices;

import com.acme.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link com.acme.center.platform.learning.domain.model.aggregates.Course} aggregate.
 */
public interface CourseCommandService {
    Result<Long, ApplicationError> handle(CreateCourseCommand command);
}
