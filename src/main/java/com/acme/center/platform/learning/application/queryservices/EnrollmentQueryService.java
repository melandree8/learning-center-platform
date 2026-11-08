package com.acme.center.platform.learning.application.queryservices;
import com.acme.center.platform.learning.domain.model.queries.GetEnrollmentByIdQuery;

import com.acme.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.center.platform.learning.domain.model.queries.GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery;

import java.util.Optional;

/**
 * Application service contract for enrollment read queries.
 */
public interface EnrollmentQueryService {
    Optional<Enrollment> handle(GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery query);

    Optional<Enrollment> handle(GetEnrollmentByIdQuery query);
}
