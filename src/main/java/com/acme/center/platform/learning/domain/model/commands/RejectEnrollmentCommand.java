package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to reject an enrollment
 */
public record RejectEnrollmentCommand(Long enrollmentId) {
    public RejectEnrollmentCommand {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("enrollmentId cannot be null or less than 1");
        }
    }
}
