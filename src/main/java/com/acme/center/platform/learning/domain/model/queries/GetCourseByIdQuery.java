package com.acme.center.platform.learning.domain.model.queries;

/**
 * Query to get course by id.
 *
 * @param courseId The ID of the course to retrieve.
 */
public record GetCourseByIdQuery(Long courseId) {
    public GetCourseByIdQuery {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId cannot be null or less than or equal to 0");
        }
    }
}
