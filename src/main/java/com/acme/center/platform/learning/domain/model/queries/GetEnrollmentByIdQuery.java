package com.acme.center.platform.learning.domain.model.queries;

/**
 * Query to get an enrollment by its id.
 */
public record GetEnrollmentByIdQuery(Long enrollmentId) {
    public GetEnrollmentByIdQuery {
        if (enrollmentId == null || enrollmentId <= 0)
            throw new IllegalArgumentException("enrollmentId cannot be null or less than or equal to 0");
    }
}
