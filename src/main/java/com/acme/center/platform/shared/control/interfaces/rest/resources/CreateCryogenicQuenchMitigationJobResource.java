package com.acme.center.platform.shared.control.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request resource used to create a cryogenic quench mitigation job.
 *
 * @author u202116018
 */
@Schema(description = "Payload to create a cryogenic quench mitigation job")
public record CreateCryogenicQuenchMitigationJobResource(
        @NotNull
        @Schema(description = "HTS magnet node identifier", example = "1")
        Long magnetNodeId,

        @NotBlank
        @Schema(description = "Helium injection script with CFS firmware header and Base64 signature")
        String heliumInjectionScript,

        @NotBlank
        @Schema(description = "Mitigation urgency", example = "INTERMEDIATE",
                allowableValues = {"LOW_BIAS", "INTERMEDIATE", "CRITICAL_QUENCH", "CATASTROPHIC_VENT"})
        String mitigationUrgency,

        @NotBlank
        @Schema(description = "Trigger timestamp", example = "2026-07-17 10:15:30", pattern = "yyyy-MM-dd HH:mm:ss")
        String triggeredAt) {
}
