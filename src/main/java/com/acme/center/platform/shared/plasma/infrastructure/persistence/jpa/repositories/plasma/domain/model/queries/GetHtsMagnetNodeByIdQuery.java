package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries;

/**
 * Query to retrieve an HTS magnet node by identity.
 *
 * @param magnetNodeId magnet node identity
 * @author u202116018
 */
public record GetHtsMagnetNodeByIdQuery(Long magnetNodeId) {
}
