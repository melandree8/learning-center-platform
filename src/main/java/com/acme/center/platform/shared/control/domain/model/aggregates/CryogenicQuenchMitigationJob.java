package com.acme.center.platform.shared.control.domain.model.aggregates;

import com.cfs.sparc.platform.u202116018.control.domain.model.commands.CreateCryogenicQuenchMitigationJobCommand;
import com.cfs.sparc.platform.u202116018.control.domain.model.events.CryogenicQuenchMitigationJobCreatedEvent;
import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;
import com.cfs.sparc.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * CryogenicQuenchMitigationJob aggregate root representing an automated quench mitigation order.
 *
 * @author u202116018
 */
public class CryogenicQuenchMitigationJob extends AbstractDomainAggregateRoot<CryogenicQuenchMitigationJob> {

    private static final String SCRIPT_PREFIX = "CFS-SPARC-CRYO 4.2;\n";
    private static final Pattern BASE64_172 = Pattern.compile("^[A-Za-z0-9+/]{172}$");

    @Getter
    private Long id;
    @Getter
    private Long magnetNodeId;
    @Getter
    private String heliumInjectionScript;
    @Getter
    private MitigationUrgency mitigationUrgency;
    @Getter
    private LocalDateTime triggeredAt;

    private CryogenicQuenchMitigationJob(
            Long id,
            Long magnetNodeId,
            String heliumInjectionScript,
            MitigationUrgency mitigationUrgency,
            LocalDateTime triggeredAt) {
        this.id = id;
        this.magnetNodeId = validateMagnetNodeId(magnetNodeId);
        this.heliumInjectionScript = validateScript(heliumInjectionScript);
        this.mitigationUrgency = Objects.requireNonNull(mitigationUrgency, "validation.job.urgency.required");
        this.triggeredAt = validateTriggeredAt(triggeredAt);
    }

    public CryogenicQuenchMitigationJob(CreateCryogenicQuenchMitigationJobCommand command) {
        this(null, command.magnetNodeId(), command.heliumInjectionScript(), command.mitigationUrgency(), command.triggeredAt());
    }

    public static CryogenicQuenchMitigationJob reconstitute(
            Long id,
            Long magnetNodeId,
            String heliumInjectionScript,
            MitigationUrgency mitigationUrgency,
            LocalDateTime triggeredAt) {
        return new CryogenicQuenchMitigationJob(id, magnetNodeId, heliumInjectionScript, mitigationUrgency, triggeredAt);
    }

    public void onCreated() {
        registerDomainEvent(CryogenicQuenchMitigationJobCreatedEvent.from(this));
    }

    private static Long validateMagnetNodeId(Long magnetNodeId) {
        if (magnetNodeId == null || magnetNodeId < 1) {
            throw new IllegalArgumentException("validation.job.magnet-node-id.required");
        }
        return magnetNodeId;
    }

    private static String validateScript(String script) {
        if (script == null || script.isBlank()) {
            throw new IllegalArgumentException("validation.job.script.blank");
        }
        if (!script.startsWith(SCRIPT_PREFIX)) {
            throw new IllegalArgumentException("validation.job.script.format");
        }
        String signature = script.substring(SCRIPT_PREFIX.length());
        if (!BASE64_172.matcher(signature).matches()) {
            throw new IllegalArgumentException("validation.job.script.signature");
        }
        return script;
    }

    private static LocalDateTime validateTriggeredAt(LocalDateTime triggeredAt) {
        if (triggeredAt == null) {
            throw new IllegalArgumentException("validation.job.triggered-at.required");
        }
        if (triggeredAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("validation.job.triggered-at.future");
        }
        return triggeredAt;
    }
}
