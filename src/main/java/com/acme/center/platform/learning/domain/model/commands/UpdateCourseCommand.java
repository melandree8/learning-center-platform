package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to update a course
 * @param courseId the course id. Cannot be null or less than 1
 * @param title the course title. Cannot be null or blank
 * @param description the course description. Cannot be null or blank
 */
public record UpdateCourseCommand(Long courseId, String title, String description) {
    public UpdateCourseCommand {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("validation.course-id.required");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("validation.course.title.blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("validation.course.description.blank");
        }
    }
}
