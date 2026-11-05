package com.acme.center.platform.learning.domain.model.aggregates;

import com.acme.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.center.platform.learning.domain.model.valueobjects.LearningPath;
import com.acme.center.platform.learning.domain.model.valueobjects.TutorialId;
import com.acme.center.platform.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

/**
 * Course aggregate root.
 *
 * <p>Represents a course within the learning platform, defined by a title, a description,
 * and a learning path of tutorials.</p>
 */
@Getter
public class Course extends AbstractDomainAggregateRoot<Course> {
    private Long id;

    private String title;

    private String description;

    private LearningPath learningPath;

    public Course() {
        this.title = Strings.EMPTY;
        this.description = Strings.EMPTY;
        this.learningPath = new LearningPath();
    }

    public Course(String title, String description) {
        this.title = title != null ? title : Strings.EMPTY;
        this.description = description != null ? description : Strings.EMPTY;
        this.learningPath = new LearningPath();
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
     * @param learningPath the learning path
     * @return the reconstituted Course instance
     */
    public static Course reconstitute(Long id, String title, String description, LearningPath learningPath) {
        var course = new Course(title, description);
        course.id = id;
        course.learningPath = learningPath != null ? learningPath : new LearningPath();
        return course;
    }

    public Course updateInformation(String title, String description) {
        this.title = title;
        this.description = description;
        return this;
    }

    public void addTutorialToLearningPath(TutorialId tutorialId) {
        this.learningPath.addItem(this, tutorialId);
    }
}
