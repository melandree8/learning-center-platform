package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to cancel an enrollment
 */
public record CancelEnrollmentCommand(Long enrollmentId) {
    public CancelEnrollmentCommand {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("enrollmentId cannot be null or less than 1");
        }
    }
}
