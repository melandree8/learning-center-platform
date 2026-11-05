package com.acme.center.platform.learning.domain.model.aggregates;

import com.acme.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.center.platform.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

/**
 * Course aggregate root.
 *
 * <p>Represents a course within the learning platform, defined by a title and a description.</p>
 */
@Getter
public class Course extends AbstractDomainAggregateRoot<Course> {
    private Long id;

    private String title;

    private String description;

    public Course() {
        this.title = Strings.EMPTY;
        this.description = Strings.EMPTY;
    }

    public Course(String title, String description) {
        this.title = title != null ? title : Strings.EMPTY;
        this.description = description != null ? description : Strings.EMPTY;
    }

    public Course(CreateCourseCommand command) {
        this(command.title(), command.description());
    }

    /**
     * Reconstitutes an existing course from persistence state.
     *
     * @param id the unique identifier
     * @param title the title
     * @param description the description
     * @return the reconstituted Course instance
     */
    public static Course reconstitute(Long id, String title, String description) {
        var course = new Course(title, description);
        course.id = id;
        return course;
    }

    public Course updateInformation(String title, String description) {
        this.title = title;
        this.description = description;
        return this;
    }
}
