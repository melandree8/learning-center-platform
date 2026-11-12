package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to reject an enrollment
 */
public record RejectEnrollmentCommand(Long enrollmentId) {
    public RejectEnrollmentCommand {
        if (enrollmentId == null || enrollmentId <= 0) {
            throw new IllegalArgumentException("validation.enrollment-id.required");
        }
    }
}
