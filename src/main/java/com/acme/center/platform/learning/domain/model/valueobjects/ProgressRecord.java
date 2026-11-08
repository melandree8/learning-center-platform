package com.acme.center.platform.learning.domain.model.valueobjects;

import com.acme.center.platform.learning.domain.model.aggregates.Enrollment;
import com.acme.center.platform.learning.domain.model.entities.ProgressRecordItem;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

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

    public long calculateDaysElapsedForEnrollment(Enrollment enrollment) {
        return progressRecordItems.stream()
                .filter(progressRecordItem -> progressRecordItem.getEnrollment().equals(enrollment))
                .mapToLong(ProgressRecordItem::calculateDaysElapsed)
                .sum();
    }
}
