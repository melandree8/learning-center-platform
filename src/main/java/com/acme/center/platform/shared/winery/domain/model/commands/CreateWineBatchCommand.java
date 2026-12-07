package com.acme.center.platform.shared.winery.domain.model.commands;

/**
 * Command to create a wine batch.
 *
 * @param batchCode      unique batch code
 * @param bottleEstimate estimated bottle count
 * @param phLevel        fermentation pH level
 * @param sugarDensity   fermentation sugar density
 * @author u202116018
 */
public record CreateWineBatchCommand(
        String batchCode,
        Integer bottleEstimate,
        Double phLevel,
        Double sugarDensity) {
}

