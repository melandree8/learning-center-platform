package com.acme.center.platform.learning.domain.model.aggregates;

import com.acme.center.platform.learning.domain.model.events.TutorialCompletedEvent;
import com.acme.center.platform.learning.domain.model.valueobjects.TutorialId;

import com.acme.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
import com.acme.center.platform.learning.domain.model.valueobjects.CourseId;
import com.acme.center.platform.learning.domain.model.valueobjects.EnrollmentStatus;
import com.acme.center.platform.learning.domain.model.valueobjects.LearningPath;
import com.acme.center.platform.learning.domain.model.valueobjects.ProgressRecord;
import com.acme.center.platform.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.util.Objects;

/**
 * Enrollment aggregate root.
 *
 * <p>Represents a learner enrollment in a specific course and governs enrollment state
 * transitions and tutorial completion progress.</p>
 */
@Getter
public class Enrollment extends AbstractDomainAggregateRoot<Enrollment> {
    private Long id;

    private AcmeStudentRecordId acmeStudentRecordId;

    private CourseId courseId;

    private ProgressRecord progressRecord;

    private EnrollmentStatus status;

    protected Enrollment() {
        this.progressRecord = new ProgressRecord();
    }

    public Enrollment(AcmeStudentRecordId acmeStudentRecordId, CourseId courseId) {
        this.acmeStudentRecordId = Objects.requireNonNull(acmeStudentRecordId, "studentRecordId is required");
        this.courseId = Objects.requireNonNull(courseId, "courseId is required");
        this.status = EnrollmentStatus.REQUESTED;
        this.progressRecord = new ProgressRecord();
    }

    /**
     * Reconstitutes an existing enrollment from persistence state.
     *
     * @param id the unique identifier
     * @param acmeStudentRecordId the Acme student record id
     * @param courseId the course id for the enrollment
     * @param status the current enrollment status
     * @param progressRecord the progress record
     * @return the reconstituted Enrollment instance
     */
    public static Enrollment reconstitute(
            Long id,
            AcmeStudentRecordId acmeStudentRecordId,
            CourseId courseId,
            EnrollmentStatus status,
            ProgressRecord progressRecord) {
        var enrollment = new Enrollment(acmeStudentRecordId, courseId);
        enrollment.id = id;
        enrollment.status = status;
        enrollment.progressRecord = progressRecord != null ? progressRecord : new ProgressRecord();
        return enrollment;
    }

    public void confirm(LearningPath learningPath) {
        if (this.status != EnrollmentStatus.REQUESTED)
            throw new IllegalStateException("Cannot confirm an enrollment that is %s".formatted(getStatusName()));
        this.status = EnrollmentStatus.CONFIRMED;
        this.progressRecord.initializeProgressRecord(this, learningPath);
    }

    public boolean isConfirmed() {
        return this.status == EnrollmentStatus.CONFIRMED;
    }

    public boolean isRejected() {
        return this.status == EnrollmentStatus.REJECTED;
    }

    public boolean isCancelled() {
        return this.status == EnrollmentStatus.CANCELLED;
    }

    public String getStatusName() {
        return this.status.name().toLowerCase();
    }

    public long calculateDaysElapsed() {
        return progressRecord.calculateDaysElapsedForEnrollment(this);
    }

    public void reject() {
        if (this.status != EnrollmentStatus.REQUESTED)
            throw new IllegalStateException("Cannot reject an enrollment that is %s".formatted(getStatusName()));
        this.status = EnrollmentStatus.REJECTED;
    }

    public void cancel() {
        if (this.status == EnrollmentStatus.REJECTED || this.status == EnrollmentStatus.CANCELLED)
            throw new IllegalStateException("Cannot cancel an enrollment that is %s".formatted(getStatusName()));
        this.status = EnrollmentStatus.CANCELLED;
    }

    public void completeTutorial(TutorialId tutorialId, LearningPath learningPath) {
        if (!isConfirmed())
            throw new IllegalStateException("Only confirmed enrollments can complete tutorials");
        this.progressRecord.completeTutorial(tutorialId, learningPath);
        this.registerDomainEvent(new TutorialCompletedEvent(this, this.getId(), tutorialId));
    }
}
