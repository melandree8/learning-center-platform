package com.acme.center.platform.shared.sales.domain.model.valueobjects;

import java.time.LocalDateTime;

/**
 * OrderedAt value object.
 *
 * <p>Encapsulates the order timestamp constraint: it cannot be greater than now.</p>
 *
 * @param value order timestamp
 * @author u202116018
 */
public record OrderedAt(LocalDateTime value) {

    public OrderedAt {
        if (value == null) {
            throw new IllegalArgumentException("validation.wine-order.ordered-at.required");
        }
        if (value.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("validation.wine-order.ordered-at.future");
        }
    }

    /**
     * Returns the raw order timestamp.
     *
     * @return ordered-at value
     */
    public LocalDateTime getValue() {
        return value;
    }
}
