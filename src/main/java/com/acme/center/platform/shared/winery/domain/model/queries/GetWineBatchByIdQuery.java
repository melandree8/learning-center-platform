package com.acme.center.platform.shared.winery.domain.model.queries;

/**
 * Query to retrieve a wine batch by identity.
 *
 * @param wineBatchId wine batch identity
 * @author u202116018
 */
public record GetWineBatchByIdQuery(Long wineBatchId) {
}
