package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.CreateHtsMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.valueobjects.MagneticStabilityStatus;
import com.cfs.sparc.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.cfs.sparc.platform.u202116018.shared.domain.model.valueobjects.MagneticFieldTelemetry;
import lombok.Getter;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * HtsMagnetNode aggregate root representing a superconducting magnet control node.
 *
 * @author u202116018
 */
public class HtsMagnetNode extends AbstractDomainAggregateRoot<HtsMagnetNode> {

    private static final Pattern SERIAL_PATTERN = Pattern.compile("^CFS-HTS-ZONE-[A-Z0-9]{5}$");
    private static final double MAX_STABLE_MAGNITUDE = 8.5000;
    private static final double MIN_SAFE_MARGIN = 0.9925;

    @Getter
    private Long id;
    @Getter
    private String cryoZoneSerialNumber;
    @Getter
    private Integer coolingChannelCount;
    @Getter
    private MagneticFieldTelemetry magneticFieldTelemetry;
    @Getter
    private Long activeQuenchJobId;
    @Getter
    private boolean confinementBlocked;
    @Getter
    private Long version;

    private HtsMagnetNode(
            Long id,
            String cryoZoneSerialNumber,
            Integer coolingChannelCount,
            MagneticFieldTelemetry magneticFieldTelemetry,
            Long activeQuenchJobId,
            boolean confinementBlocked,
            Long version) {
        this.id = id;
        this.cryoZoneSerialNumber = validateSerial(cryoZoneSerialNumber);
        this.coolingChannelCount = validateCoolingChannels(coolingChannelCount);
        this.magneticFieldTelemetry = Objects.requireNonNull(magneticFieldTelemetry, "validation.magnet.telemetry.required");
        this.activeQuenchJobId = activeQuenchJobId;
        this.confinementBlocked = confinementBlocked;
        this.version = version;
    }

    public HtsMagnetNode(CreateHtsMagnetNodeCommand command) {
        this(
                null,
                command.cryoZoneSerialNumber(),
                command.coolingChannelCount(),
                new MagneticFieldTelemetry(
                        command.bXFlux(),
                        command.bYFlux(),
                        command.bZFlux(),
                        command.quenchSafetyMargin()),
                null,
                false,
                null);
    }

    public static HtsMagnetNode reconstitute(
            Long id,
            String cryoZoneSerialNumber,
            Integer coolingChannelCount,
            MagneticFieldTelemetry magneticFieldTelemetry,
            Long activeQuenchJobId,
            boolean confinementBlocked,
            Long version) {
        return new HtsMagnetNode(
                id,
                cryoZoneSerialNumber,
                coolingChannelCount,
                magneticFieldTelemetry,
                activeQuenchJobId,
                confinementBlocked,
                version);
    }

    /**
     * Business method evaluating plasma confinement eligibility.
     *
     * @return false when an active quench job blocks confinement for critical urgencies
     */
    public boolean isEligibleForPlasmaConfinement() {
        return !(activeQuenchJobId != null && confinementBlocked);
    }

    /**
     * Calculates the runtime magnetic stability status invariant.
     *
     * @return STABLE or QUENCH_RISK_DETECTED
     */
    public MagneticStabilityStatus calculateMagneticStabilityStatus() {
        double magnitude = magneticFieldTelemetry.weightedEllipticalMagnitude();
        boolean telemetryStable = magnitude <= MAX_STABLE_MAGNITUDE
                && magneticFieldTelemetry.quenchSafetyMargin() >= MIN_SAFE_MARGIN;
        if (telemetryStable && isEligibleForPlasmaConfinement()) {
            return MagneticStabilityStatus.STABLE;
        }
        return MagneticStabilityStatus.QUENCH_RISK_DETECTED;
    }

    public boolean hasAlreadyProcessedJob(Long jobId) {
        return Objects.equals(this.activeQuenchJobId, jobId);
    }

    /**
     * Applies a mitigation job outcome to this magnet node.
     *
     * @param jobId               mitigation job identity
     * @param confinementBlocking whether urgency blocks plasma confinement
     */
    public void registerMitigationJob(Long jobId, boolean confinementBlocking) {
        if (jobId == null || jobId < 1) {
            throw new IllegalArgumentException("validation.job.id.required");
        }
        if (Objects.equals(this.activeQuenchJobId, jobId)) {
            return;
        }
        this.activeQuenchJobId = jobId;
        this.confinementBlocked = confinementBlocking;
    }

    private static String validateSerial(String serial) {
        if (serial == null || serial.isBlank()) {
            throw new IllegalArgumentException("validation.magnet.serial.blank");
        }
        if (!SERIAL_PATTERN.matcher(serial).matches()) {
            throw new IllegalArgumentException("validation.magnet.serial.format");
        }
        return serial;
    }

    private static Integer validateCoolingChannels(Integer count) {
        if (count == null) {
            throw new IllegalArgumentException("validation.magnet.channels.required");
        }
        if (count < 32 || count > 1024) {
            throw new IllegalArgumentException("validation.magnet.channels.range");
        }
        return count;
    }
}
