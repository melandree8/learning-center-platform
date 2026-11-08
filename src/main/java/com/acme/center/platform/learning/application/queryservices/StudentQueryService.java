package com.acme.center.platform.learning.application.queryservices;

import com.acme.center.platform.learning.domain.model.aggregates.Student;
import com.acme.center.platform.learning.domain.model.queries.ExistsByAcmeStudentRecordIdQuery;
import com.acme.center.platform.learning.domain.model.queries.GetStudentByAcmeStudentRecordIdQuery;

import java.util.Optional;

/**
 * Application service contract for student read queries.
 */
public interface StudentQueryService {
    Optional<Student> handle(GetStudentByAcmeStudentRecordIdQuery query);

    boolean handle(ExistsByAcmeStudentRecordIdQuery query);
}
