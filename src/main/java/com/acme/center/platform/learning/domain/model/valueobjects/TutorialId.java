package com.acme.center.platform.learning.domain.model.valueobjects;

/**
 * Value object representing the unique identifier of a tutorial.
 *
 * @param tutorialId The unique identifier of the tutorial. It cannot be null or less than 0.
 */
public record TutorialId(Long tutorialId) {
    public TutorialId {
        if (tutorialId == null || tutorialId < 0) {
            throw new IllegalArgumentException("TutorialId cannot be null or less than 0");
        }
    }
}
