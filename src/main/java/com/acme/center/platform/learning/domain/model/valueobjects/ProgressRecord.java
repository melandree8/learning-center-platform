package com.acme.center.platform.learning.domain.model.valueobjects;

import com.acme.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.center.platform.learning.domain.model.entities.ProgressRecordItem;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Gatherers;

/**
 * ProgressRecord value object.
 *
 * <p>Represents the progress record for a student's enrollment in a course.</p>
 */
public class ProgressRecord {
    @Getter
    private List<ProgressRecordItem> progressRecordItems;

    public ProgressRecord() {
        progressRecordItems = new ArrayList<>();
    }

    public void setProgressRecordItems(List<ProgressRecordItem> progressRecordItems) {
        this.progressRecordItems = progressRecordItems == null ? new ArrayList<>() : progressRecordItems;
    }

    public void initializeProgressRecord(Enrollment enrollment, LearningPath learningPath) {
        if (learningPath.isEmpty()) return;
        TutorialId tutorialId = learningPath.getFirstTutorialInLearningPath();
        ProgressRecordItem progressRecordItem = new ProgressRecordItem(enrollment, tutorialId);
        progressRecordItems.add(progressRecordItem);
    }

    private ProgressRecordItem getProgressRecordItemWithTutorialId(TutorialId tutorialId) {
        return progressRecordItems.stream()
                .filter(progressRecordItem -> progressRecordItem.getTutorialId().equals(tutorialId))
                .findFirst()
                .orElse(null);
    }

    private boolean hasAnItemInProgress() {
        return progressRecordItems.stream().anyMatch(ProgressRecordItem::isInProgress);
    }

    public void startTutorial(TutorialId tutorialId) {
        if (hasAnItemInProgress()) throw new IllegalStateException("A tutorial is already in progress");

        ProgressRecordItem progressRecordItem = getProgressRecordItemWithTutorialId(tutorialId);
        if (progressRecordItem != null) {
            if (progressRecordItem.isNotStarted()) progressRecordItem.start();
            else throw new IllegalStateException("Tutorial with given Id is already started or completed");
        } else throw new IllegalArgumentException("validation.progress-record.tutorial-not-found");
    }

    public void completeTutorial(TutorialId tutorialId, LearningPath learningPath) {
        ProgressRecordItem progressRecordItem = getProgressRecordItemWithTutorialId(tutorialId);
        if (progressRecordItem != null) {
            if (progressRecordItem.isCompleted())
                throw new IllegalStateException("Tutorial is already completed");
            progressRecordItem.complete();
        }
        else throw new IllegalArgumentException("validation.progress-record.tutorial-not-found");
        if (learningPath.isLastTutorialInLearningPath(tutorialId)) return;
        TutorialId nextTutorialId = learningPath.getNextTutorialInLearningPath(tutorialId);
        if (nextTutorialId != null) {
            ProgressRecordItem nextProgressRecordItem = new ProgressRecordItem(progressRecordItem.getEnrollment(), nextTutorialId);
            progressRecordItems.add(nextProgressRecordItem);
        }
    }

    public long calculateDaysElapsedForEnrollment(Enrollment enrollment) {
        return progressRecordItems.stream()
                .filter(progressRecordItem -> progressRecordItem.getEnrollment().equals(enrollment))
                .mapToLong(ProgressRecordItem::calculateDaysElapsed)
                .sum();
    }

    public record ProgressMilestone(TutorialId tutorialId, long cumulativeDaysElapsed) {}

    public List<ProgressMilestone> calculateProgressMilestones() {
        return progressRecordItems.stream()
                .filter(item -> !item.isNotStarted())
                .gather(Gatherers.scan(
                        () -> new ProgressMilestone(new TutorialId(0L), 0L),
                        (acc, item) -> new ProgressMilestone(
                                item.getTutorialId(),
                                acc.cumulativeDaysElapsed() + item.calculateDaysElapsed()
                        )
                ))
                .filter(milestone -> milestone.tutorialId().tutorialId() > 0L)
                .toList();
    }
}
