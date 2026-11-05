package com.acme.center.platform.learning.domain.repositories;

import com.acme.center.platform.learning.domain.model.aggregates.Course;

import java.util.Optional;

/**
 * Learning course repository port.
 */
public interface CourseRepository {
    Optional<Course> findById(Long id);

    Course save(Course course);

    boolean existsByTitle(String title);
}
