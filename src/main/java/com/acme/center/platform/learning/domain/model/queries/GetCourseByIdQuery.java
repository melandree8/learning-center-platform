package com.acme.center.platform.learning.domain.model.queries;

/**
 * Query to get course by id.
 *
 * @param courseId The ID of the course to retrieve.
 */
public record GetCourseByIdQuery(Long courseId) {
}
