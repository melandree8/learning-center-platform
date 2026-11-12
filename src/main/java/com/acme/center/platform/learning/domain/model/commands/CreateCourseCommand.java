package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to create a course.
 *
 * @param title The title of the course. Cannot be null or blank.
 * @param description The description of the course. Cannot be null or blank.
 */
public record CreateCourseCommand(String title, String description) {
    public CreateCourseCommand {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("validation.course.title.blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("validation.course.description.blank");
        }
    }
}