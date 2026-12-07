package com.acme.center.platform.shared.winery.interfaces.rest.resources;

/**
 * REST resource representing fermentation metrics.
 *
 * @param phLevel      acidity level
 * @param sugarDensity sugar density
 * @author u202116018
 */
public record MetricsResource(Double phLevel, Double sugarDensity) {
}
