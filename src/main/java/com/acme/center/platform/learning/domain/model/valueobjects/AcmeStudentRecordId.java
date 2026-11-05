package com.acme.center.platform.learning.domain.model.valueobjects;

import java.util.UUID;

/**
 * Value object representing the student record id.
 *
 * @param studentRecordId The student record id. It must be a valid UUID string.
 */
public record AcmeStudentRecordId(String studentRecordId) {
    public AcmeStudentRecordId() {
        this(UUID.randomUUID().toString());
    }

    public AcmeStudentRecordId {
        if (studentRecordId == null || studentRecordId.isBlank()) {
            throw new IllegalArgumentException("Student record id cannot be null or empty");
        }
        try {
            UUID.fromString(studentRecordId);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Student record id must be a valid UUID", exception);
        }
    }
}
