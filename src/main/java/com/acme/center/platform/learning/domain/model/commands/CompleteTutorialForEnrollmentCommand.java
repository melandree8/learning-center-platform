package com.acme.center.platform.learning.domain.model.commands;

import com.acme.center.platform.learning.domain.model.valueobjects.TutorialId;

/**
 * Command to complete a tutorial for an enrollment
 */
public record CompleteTutorialForEnrollmentCommand(Long enrollmentId, TutorialId tutorialId) {
    public CompleteTutorialForEnrollmentCommand {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("enrollmentId cannot be null or less than 1");
        }
        if (tutorialId == null || tutorialId.tutorialId() <= 0) {
            throw new IllegalArgumentException("tutorialId cannot be null or less than 1");
        }
    }
}
