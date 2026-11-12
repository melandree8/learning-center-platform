package com.acme.center.platform.iam.domain.repositories;

import com.acme.center.platform.iam.domain.model.aggregates.User;

public interface UserRepository {
    User save(User user);

    boolean existsByUsername(String username);
}
