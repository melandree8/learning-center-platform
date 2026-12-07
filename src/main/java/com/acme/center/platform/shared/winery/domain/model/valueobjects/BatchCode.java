package com.acme.center.platform.shared.winery.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * BatchCode value object.
 *
 * <p>Encapsulates the strict APU batch code format {@code APU-BATCH-XXXXX}.</p>
 *
 * @param value unique batch code
 * @author u202116018
 */
public record BatchCode(String value) {

    private static final Pattern BATCH_CODE_PATTERN = Pattern.compile("^APU-BATCH-\\d{5}$");

    public BatchCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.wine-batch.batch-code.blank");
        }
        if (!BATCH_CODE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("validation.wine-batch.batch-code.format");
        }
    }

    /**
     * Returns the raw batch code string.
     *
     * @return batch code value
     */
    public String getValue() {
        return value;
    }
}
