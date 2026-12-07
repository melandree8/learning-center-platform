package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands;

/**
 * Command to create an HTS magnet node.
 *
 * @author u202116018
 */
public record CreateHtsMagnetNodeCommand(
        String cryoZoneSerialNumber,
        Integer coolingChannelCount,
        Double bXFlux,
        Double bYFlux,
        Double bZFlux,
        Double quenchSafetyMargin) {
}
