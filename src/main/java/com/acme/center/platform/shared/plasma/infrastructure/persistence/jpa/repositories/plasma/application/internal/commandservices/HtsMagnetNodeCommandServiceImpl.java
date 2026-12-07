package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.internal.commandservices;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.commandservices.HtsMagnetNodeCommandService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.CreateHtsMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.RegisterMitigationOnMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.SeedHtsMagnetNodesCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories.HtsMagnetNodeRepository;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories.ProcessedMitigationLogRepository;
import com.cfs.sparc.platform.u202116018.shared.application.result.ApplicationError;
import com.cfs.sparc.platform.u202116018.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application service that executes HTS magnet node commands.
 *
 * @author u202116018
 */
@Service
public class HtsMagnetNodeCommandServiceImpl implements HtsMagnetNodeCommandService {

    private final HtsMagnetNodeRepository htsMagnetNodeRepository;
    private final ProcessedMitigationLogRepository processedMitigationLogRepository;

    public HtsMagnetNodeCommandServiceImpl(
            HtsMagnetNodeRepository htsMagnetNodeRepository,
            ProcessedMitigationLogRepository processedMitigationLogRepository) {
        this.htsMagnetNodeRepository = htsMagnetNodeRepository;
        this.processedMitigationLogRepository = processedMitigationLogRepository;
    }

    @Override
    public Result<HtsMagnetNode, ApplicationError> handle(CreateHtsMagnetNodeCommand command) {
        try {
            if (htsMagnetNodeRepository.existsByCryoZoneSerialNumber(command.cryoZoneSerialNumber())) {
                return Result.failure(ApplicationError.conflict(
                        "HtsMagnetNode",
                        "A magnet node with serial '%s' already exists".formatted(command.cryoZoneSerialNumber())));
            }
            return Result.success(htsMagnetNodeRepository.save(new HtsMagnetNode(command)));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("HtsMagnetNode", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("HtsMagnetNode creation", e.getMessage()));
        }
    }

    @Override
    public void handle(SeedHtsMagnetNodesCommand command) {
        if (htsMagnetNodeRepository.existsAny()) {
            return;
        }
        var seeds = List.of(
                new CreateHtsMagnetNodeCommand("CFS-HTS-ZONE-A0001", 64, 1.20, 2.10, 1.10, 0.9950),
                new CreateHtsMagnetNodeCommand("CFS-HTS-ZONE-B0108", 256, 3.50, 4.20, 2.20, 0.9935),
                new CreateHtsMagnetNodeCommand("CFS-HTS-ZONE-C0256", 512, 5.10, 6.10, 6.30, 0.9720),
                new CreateHtsMagnetNodeCommand("CFS-HTS-ZONE-D1024", 1024, 0.50, 0.80, 0.40, 0.9995)
        );
        seeds.forEach(seed -> htsMagnetNodeRepository.save(new HtsMagnetNode(seed)));
    }

    @Override
    @Transactional
    public Result<HtsMagnetNode, ApplicationError> handle(RegisterMitigationOnMagnetNodeCommand command) {
        try {
            if (processedMitigationLogRepository.existsByJobId(command.jobId())) {
                return htsMagnetNodeRepository.findById(command.magnetNodeId())
                        .map(Result::<HtsMagnetNode, ApplicationError>success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("HtsMagnetNode", command.magnetNodeId().toString())));
            }
            var magnetOptional = htsMagnetNodeRepository.findById(command.magnetNodeId());
            if (magnetOptional.isEmpty()) {
                return Result.failure(ApplicationError.notFound("HtsMagnetNode", command.magnetNodeId().toString()));
            }
            var magnetNode = magnetOptional.get();
            magnetNode.registerMitigationJob(command.jobId(), command.confinementBlocking());
            var saved = htsMagnetNodeRepository.save(magnetNode);
            processedMitigationLogRepository.registerProcessedJob(command.jobId(), command.magnetNodeId());
            return Result.success(saved);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("HtsMagnetNode", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("HtsMagnetNode mitigation registration", e.getMessage()));
        }
    }
}
