package com.acme.center.platform.shared.winery.domain.model.valueobjects;

/**
 * BottleEstimate value object.
 *
 * <p>Encapsulates the allowed bottle estimate range for a wine batch.</p>
 *
 * @param value estimated bottle count
 * @author u202116018
 */
public record BottleEstimate(Integer value) {

    private static final int MIN_BOTTLES = 50;
    private static final int MAX_BOTTLES = 1500;

    public BottleEstimate {
        if (value == null) {
            throw new IllegalArgumentException("validation.wine-batch.bottle-estimate.required");
        }
        if (value < MIN_BOTTLES || value > MAX_BOTTLES) {
            throw new IllegalArgumentException("validation.wine-batch.bottle-estimate.range");
        }
    }

    /**
     * Returns the raw bottle estimate.
     *
     * @return bottle estimate value
     */
    public Integer getValue() {
        return value;
    }
}

