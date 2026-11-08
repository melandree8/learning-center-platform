package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to confirm an enrollment
 */
public record ConfirmEnrollmentCommand(Long enrollmentId) {
    public ConfirmEnrollmentCommand {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("enrollmentId cannot be null or less than 1");
        }
    }
}
