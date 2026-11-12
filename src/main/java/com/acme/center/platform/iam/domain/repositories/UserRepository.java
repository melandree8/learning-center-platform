package com.acme.center.platform.iam.domain.repositories;

import com.acme.center.platform.iam.domain.model.aggregates.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);

    User save(User user);

    boolean existsByUsername(String username);
}
