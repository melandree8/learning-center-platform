package com.acme.center.platform.shared.sales.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 * SommelierNotes value object.
 *
 * <p>Encapsulates exclusive reservation notes that must start with
 * {@code RESERVA EXCLUSIVA:} followed by an 8-character alphanumeric code.</p>
 *
 * @param value reservation notes
 * @author u202116018
 */
public record SommelierNotes(String value) {

    private static final Pattern SOMMELIER_NOTES_PATTERN =
            Pattern.compile("^RESERVA EXCLUSIVA:[A-Za-z0-9]{8}.*");

    public SommelierNotes {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.wine-order.sommelier-notes.blank");
        }
        if (!SOMMELIER_NOTES_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("validation.wine-order.sommelier-notes.format");
        }
    }

    /**
     * Returns the raw sommelier notes.
     *
     * @return notes value
     */
    public String getValue() {
        return value;
    }
}
