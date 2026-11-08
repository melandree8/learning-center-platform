package com.acme.center.platform.learning.domain.repositories;

import com.acme.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;

import java.util.List;
import java.util.Optional;

/**
 * Learning enrollment repository port.
 */
public interface EnrollmentRepository {
    Optional<Enrollment> findById(Long id);

    List<Enrollment> findAll();

    List<Enrollment> findAllByAcmeStudentRecordId(AcmeStudentRecordId studentRecordId);

    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findByAcmeStudentRecordIdAndCourseId(AcmeStudentRecordId studentRecordId, Long courseId);

    boolean existsByCourseId(Long courseId);
}
