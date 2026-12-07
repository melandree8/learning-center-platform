package com.acme.center.platform.shared.control.interfaces.rest.transform;

import com.cfs.sparc.platform.u202116018.control.domain.model.commands.CreateCryogenicQuenchMitigationJobCommand;
import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.resources.CreateCryogenicQuenchMitigationJobResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Assembler that maps a create-job resource into a domain command.
 *
 * @author u202116018
 */
public final class CreateCryogenicQuenchMitigationJobCommandFromResourceAssembler {

    private static final DateTimeFormatter TRIGGERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CreateCryogenicQuenchMitigationJobCommandFromResourceAssembler() {
    }

    public static CreateCryogenicQuenchMitigationJobCommand toCommandFromResource(
            CreateCryogenicQuenchMitigationJobResource resource) {
        return new CreateCryogenicQuenchMitigationJobCommand(
                resource.magnetNodeId(),
                resource.heliumInjectionScript(),
                parseUrgency(resource.mitigationUrgency()),
                parseTriggeredAt(resource.triggeredAt()));
    }

    private static MitigationUrgency parseUrgency(String urgency) {
        try {
            return MitigationUrgency.valueOf(urgency.trim().toUpperCase());
        } catch (Exception ex) {
            throw new IllegalArgumentException("validation.job.urgency.invalid");
        }
    }

    private static LocalDateTime parseTriggeredAt(String triggeredAt) {
        try {
            return LocalDateTime.parse(triggeredAt, TRIGGERED_AT_FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("validation.job.triggered-at.format");
        }
    }
}
