package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA embeddable for fermentation metrics.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class MetricsPersistenceEmbeddable {

    @Column(name = "ph_level", nullable = false)
    private Double phLevel;

    @Column(name = "sugar_density", nullable = false)
    private Double sugarDensity;

    public MetricsPersistenceEmbeddable(Double phLevel, Double sugarDensity) {
        this.phLevel = phLevel;
        this.sugarDensity = sugarDensity;
    }
}
