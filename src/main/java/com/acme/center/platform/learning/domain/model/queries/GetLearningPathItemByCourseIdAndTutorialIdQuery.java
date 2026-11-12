package com.acme.center.platform.learning.domain.model.queries;

import com.acme.center.platform.learning.domain.model.valueobjects.TutorialId;

/**
 * Query to get a learning path item by course id and tutorial id.
 */
public record GetLearningPathItemByCourseIdAndTutorialIdQuery(Long courseId, TutorialId tutorialId) {
    public GetLearningPathItemByCourseIdAndTutorialIdQuery {
        if (courseId == null || courseId <= 0)
            throw new IllegalArgumentException("validation.course-id.query-positive");
        if (tutorialId == null || tutorialId.tutorialId() == null || tutorialId.tutorialId() <= 0)
            throw new IllegalArgumentException("validation.tutorial-id.query-positive");
    }
}
