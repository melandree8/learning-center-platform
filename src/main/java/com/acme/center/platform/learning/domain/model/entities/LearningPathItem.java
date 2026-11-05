package com.acme.center.platform.learning.domain.model.entities;

import com.acme.center.platform.learning.domain.model.aggregates.Course;
import com.acme.center.platform.learning.domain.model.valueobjects.TutorialId;
import lombok.Getter;

/**
 * LearningPathItem domain entity.
 *
 * <p>Represents a single item in a course's learning path. Each item links a course
 * to a tutorial and optionally points to the next item in the sequence.</p>
 */
@Getter
public class LearningPathItem {
    private Long id;

    private Course course;

    private TutorialId tutorialId;

    private LearningPathItem nextItem;

    public LearningPathItem(Course course, TutorialId tutorialId, LearningPathItem nextItem) {
        this.course = course;
        this.tutorialId = tutorialId;
        this.nextItem = nextItem;
    }

    public LearningPathItem() {
        this.tutorialId = new TutorialId(0L);
        this.nextItem = null;
    }

    /**
     * Reconstitutes an existing LearningPathItem from persistence.
     *
     * @param id the unique identifier
     * @param course the associated course
     * @param tutorialId the tutorial id
     * @param nextItem the next item in the sequence
     * @return the reconstituted LearningPathItem
     */
    public static LearningPathItem reconstitute(Long id, Course course, TutorialId tutorialId, LearningPathItem nextItem) {
        var item = new LearningPathItem(course, tutorialId, nextItem);
        item.id = id;
        return item;
    }

    public void updateNextItem(LearningPathItem nextItem) {
        this.nextItem = nextItem;
    }
}
