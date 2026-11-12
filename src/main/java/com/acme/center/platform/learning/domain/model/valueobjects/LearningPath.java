package com.acme.center.platform.learning.domain.model.valueobjects;

import com.acme.center.platform.learning.domain.model.aggregates.Course;
import com.acme.center.platform.learning.domain.model.entities.LearningPathItem;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Gatherers;

/**
 * LearningPath value object.
 *
 * <p>Represents the sequence of tutorials that make up a course, as a singly-linked
 * chain of {@link LearningPathItem}s.</p>
 */
public class LearningPath {
    @Getter
    private List<LearningPathItem> learningPathItems;

    public LearningPath() {
        this.learningPathItems = new ArrayList<>();
    }

    public void setLearningPathItems(List<LearningPathItem> learningPathItems) {
        this.learningPathItems = learningPathItems == null ? new ArrayList<>() : learningPathItems;
    }

    public LearningPathItem getLearningPathItemWithTutorialId(TutorialId tutorialId) {
        return this.getFirstLearningPathItemWhere(item -> item.getTutorialId().equals(tutorialId));
    }

    public TutorialId getNextTutorialInLearningPath(TutorialId currentTutorialId) {
        LearningPathItem nextItem = getLearningPathItemWithTutorialId(currentTutorialId).getNextItem();
        return !Objects.isNull(nextItem) ? nextItem.getTutorialId() : null;
    }

    public boolean isLastTutorialInLearningPath(TutorialId currentTutorialId) {
        return Objects.isNull(getNextTutorialInLearningPath(currentTutorialId));
    }

    public TutorialId getFirstTutorialInLearningPath() {
        return learningPathItems.getFirst().getTutorialId();
    }

    public LearningPathItem getLastItemInLearningPath() {
        return isEmpty() ? null : learningPathItems.getLast();
    }

    public boolean isSequenceConsistent() {
        if (learningPathItems.size() < 2) {
            return true;
        }
        return learningPathItems.stream()
                .gather(Gatherers.windowSliding(2))
                .allMatch(window -> window.getFirst().getNextItem() == window.getLast());
    }

    private LearningPathItem getFirstLearningPathItemWhere(Predicate<LearningPathItem> predicate) {
        return learningPathItems.stream()
                .filter(predicate)
                .findFirst()
                .orElse(null);
    }

    public boolean isEmpty() {
        return learningPathItems.isEmpty();
    }

    public void addItem(Course course, TutorialId tutorialId) {
        if (getLearningPathItemWithTutorialId(tutorialId) != null)
            throw new IllegalStateException("Tutorial is already part of the course's learning path");
        LearningPathItem learningPathItem = new LearningPathItem(course, tutorialId, null);
        LearningPathItem originalLastItem = null;
        if (!isEmpty()) originalLastItem = getLastItemInLearningPath();
        learningPathItems.add(learningPathItem);
        if (!Objects.isNull(originalLastItem)) originalLastItem.updateNextItem(learningPathItem);
    }
}
