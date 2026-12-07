package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA embeddable for magnetic field telemetry.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class MagneticFieldTelemetryPersistenceEmbeddable {

    @Column(name = "b_x_flux", nullable = false)
    private Double bXFlux;

    @Column(name = "b_y_flux", nullable = false)
    private Double bYFlux;

    @Column(name = "b_z_flux", nullable = false)
    private Double bZFlux;

    @Column(name = "quench_safety_margin", nullable = false)
    private Double quenchSafetyMargin;

    public MagneticFieldTelemetryPersistenceEmbeddable(Double bXFlux, Double bYFlux, Double bZFlux, Double quenchSafetyMargin) {
        this.bXFlux = bXFlux;
        this.bYFlux = bYFlux;
        this.bZFlux = bZFlux;
        this.quenchSafetyMargin = quenchSafetyMargin;
    }
}
