package com.acme.center.platform.learning.domain.model.valueobjects;

/**
 * Value object representing the profile id.
 *
 * <p>Links a student in the learning domain to a profile in the profiles domain.</p>
 *
 * @param profileId The profile id. It cannot be null or less than 1.
 */
public record ProfileId(Long profileId) {
    public ProfileId {
        if (profileId == null || profileId < 1) {
            throw new IllegalArgumentException("Profile id cannot be null or less than 1");
        }
    }
}
