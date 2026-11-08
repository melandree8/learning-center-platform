package com.acme.center.platform.learning.application.queryservices;

import com.acme.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.center.platform.learning.domain.model.queries.GetAllEnrollmentsByAcmeStudentRecordIdQuery;
import com.acme.center.platform.learning.domain.model.queries.GetAllEnrollmentsQuery;
import com.acme.center.platform.learning.domain.model.queries.GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery;
import com.acme.center.platform.learning.domain.model.queries.GetEnrollmentByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Application service contract for enrollment read queries.
 */
public interface EnrollmentQueryService {
    List<Enrollment> handle(GetAllEnrollmentsByAcmeStudentRecordIdQuery query);

    List<Enrollment> handle(GetAllEnrollmentsQuery query);

    Optional<Enrollment> handle(GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery query);

    Optional<Enrollment> handle(GetEnrollmentByIdQuery query);
}
