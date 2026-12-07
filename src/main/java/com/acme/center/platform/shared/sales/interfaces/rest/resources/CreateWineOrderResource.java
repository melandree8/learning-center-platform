package com.acme.center.platform.shared.sales.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request resource used to create a wine order.
 *
 * @param wineBatchId    associated wine batch identity
 * @param sommelierNotes reservation notes
 * @param orderPriority  order priority
 * @param orderedAt      order timestamp as yyyy-MM-dd HH:mm:ss
 * @author u202116018
 */
@Schema(description = "Payload to create a wine order")
public record CreateWineOrderResource(
        @NotNull
        @Schema(description = "Wine batch identifier", example = "1")
        Long wineBatchId,

        @NotBlank
        @Schema(description = "Sommelier reservation notes", example = "RESERVA EXCLUSIVA:A1B2C3D4")
        String sommelierNotes,

        @NotBlank
        @Schema(description = "Order priority", example = "HIGH", allowableValues = {"LOW", "MEDIUM", "HIGH", "CRITICAL"})
        String orderPriority,

        @NotBlank
        @Schema(description = "Order timestamp", example = "2026-07-13 10:15:30", pattern = "yyyy-MM-dd HH:mm:ss")
        String orderedAt) {
}
