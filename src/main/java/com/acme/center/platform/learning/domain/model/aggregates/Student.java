package com.acme.center.platform.learning.domain.model.aggregates;

import com.acme.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
import com.acme.center.platform.learning.domain.model.valueobjects.ProfileId;
import com.acme.center.platform.learning.domain.model.valueobjects.StudentPerformanceMetricSet;
import com.acme.center.platform.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

/**
 * Student aggregate root.
 *
 * <p>Represents a student within the learning platform, identified by an Acme Student
 * Record ID and associated with a Profile ID.</p>
 */
@Getter
public class Student extends AbstractDomainAggregateRoot<Student> {
    private Long id;

    private AcmeStudentRecordId acmeStudentRecordId;

    private ProfileId profileId;

    private StudentPerformanceMetricSet performanceMetricSet;

    public Student() {
        this.acmeStudentRecordId = new AcmeStudentRecordId();
        this.performanceMetricSet = new StudentPerformanceMetricSet();
    }

    public Student(Long profileId) {
        this();
        this.profileId = new ProfileId(profileId);
    }

    public Student(ProfileId profileId) {
        this();
        this.profileId = profileId;
    }

    /**
     * Reconstitutes an existing student from persistence state.
     *
     * @param id the unique identifier
     * @param acmeStudentRecordId the Acme student record id
     * @param profileId the profile id
     * @param performanceMetricSet the student performance metrics
     * @return the reconstituted Student instance
     */
    public static Student reconstitute(
            Long id,
            AcmeStudentRecordId acmeStudentRecordId,
            ProfileId profileId,
            StudentPerformanceMetricSet performanceMetricSet) {
        var student = new Student();
        student.id = id;
        student.acmeStudentRecordId = acmeStudentRecordId;
        student.profileId = profileId;
        student.performanceMetricSet = performanceMetricSet != null
                ? performanceMetricSet
                : new StudentPerformanceMetricSet();
        return student;
    }

    public void updateMetricsOnCourseCompleted() {
        this.performanceMetricSet = this.performanceMetricSet.incrementTotalCompletedCourses();
    }

    public void updateMetricsOnTutorialCompleted() {
        this.performanceMetricSet = this.performanceMetricSet.incrementTotalCompletedTutorials();
    }

    public String getStudentRecordId() {
        return this.acmeStudentRecordId.studentRecordId();
    }

    public Long getProfileIdValue() {
        return this.profileId.profileId();
    }

    public int getTotalCompletedCourses() {
        return this.performanceMetricSet.totalCompletedCourses();
    }

    public int getTotalCompletedTutorials() {
        return this.performanceMetricSet.totalCompletedTutorials();
    }
}
