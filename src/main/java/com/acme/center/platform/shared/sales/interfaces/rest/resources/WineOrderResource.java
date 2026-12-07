package com.acme.center.platform.shared.sales.interfaces.rest.resources;

/**
 * REST resource representing a wine order without auditing attributes.
 *
 * @param id             wine order identity
 * @param wineBatchId    associated wine batch identity
 * @param sommelierNotes reservation notes
 * @param orderPriority  order priority
 * @param orderedAt      order timestamp as yyyy-MM-dd HH:mm:ss
 * @author u202116018
 */
public record WineOrderResource(
        Long id,
        Long wineBatchId,
        String sommelierNotes,
        String orderPriority,
        String orderedAt) {
}
