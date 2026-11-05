package com.acme.center.platform.learning.application.commandservices;

import com.acme.center.platform.learning.domain.model.aggregates.Course;
import com.acme.center.platform.learning.domain.model.commands.AddTutorialToCourseLearningPathCommand;
import com.acme.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.center.platform.learning.domain.model.commands.DeleteCourseCommand;
import com.acme.center.platform.learning.domain.model.commands.UpdateCourseCommand;
import com.acme.center.platform.shared.application.result.ApplicationError;
import com.acme.center.platform.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link Course} aggregate.
 */
public interface CourseCommandService {
    Result<Long, ApplicationError> handle(CreateCourseCommand command);

    Result<Course, ApplicationError> handle(UpdateCourseCommand command);

    Result<Long, ApplicationError> handle(DeleteCourseCommand command);

    Result<Long, ApplicationError> handle(AddTutorialToCourseLearningPathCommand command);
}
