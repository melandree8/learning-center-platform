package com.acme.center.platform.profiles.domain.repositories;

import com.acme.center.platform.profiles.domain.model.aggregates.Profile;
import com.acme.center.platform.profiles.domain.model.valueobjects.EmailAddress;

/**
 * Profile repository port.
 */
public interface ProfileRepository {
    Profile save(Profile profile);

    boolean existsByEmailAddress(EmailAddress emailAddress);
}