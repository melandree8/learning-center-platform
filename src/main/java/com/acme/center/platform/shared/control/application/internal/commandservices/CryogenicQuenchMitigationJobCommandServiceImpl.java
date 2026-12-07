package com.acme.center.platform.shared.control.application.internal.commandservices;

import com.cfs.sparc.platform.u202116018.control.application.commandservices.CryogenicQuenchMitigationJobCommandService;
import com.cfs.sparc.platform.u202116018.control.application.internal.outboundservices.acl.ExternalMagnetNodeService;
import com.cfs.sparc.platform.u202116018.control.domain.exceptions.CryoZoneCompromisedException;
import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.domain.model.commands.CreateCryogenicQuenchMitigationJobCommand;
import com.cfs.sparc.platform.u202116018.control.domain.model.valueobjects.MitigationUrgency;
import com.cfs.sparc.platform.u202116018.control.domain.repositories.CryogenicQuenchMitigationJobRepository;
import com.cfs.sparc.platform.u202116018.shared.application.result.ApplicationError;
import com.cfs.sparc.platform.u202116018.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes cryogenic quench mitigation job commands.
 *
 * @author u202116018
 */
@Service
public class CryogenicQuenchMitigationJobCommandServiceImpl implements CryogenicQuenchMitigationJobCommandService {

    private final CryogenicQuenchMitigationJobRepository jobRepository;
    private final ExternalMagnetNodeService externalMagnetNodeService;

    public CryogenicQuenchMitigationJobCommandServiceImpl(
            CryogenicQuenchMitigationJobRepository jobRepository,
            ExternalMagnetNodeService externalMagnetNodeService) {
        this.jobRepository = jobRepository;
        this.externalMagnetNodeService = externalMagnetNodeService;
    }

    @Override
    public Result<CryogenicQuenchMitigationJob, ApplicationError> handle(CreateCryogenicQuenchMitigationJobCommand command) {
        try {
            if (!externalMagnetNodeService.existsMagnetNode(command.magnetNodeId())) {
                return Result.failure(ApplicationError.notFound("HtsMagnetNode", command.magnetNodeId().toString()));
            }
            boolean isStable = externalMagnetNodeService.isMagnetNodeStable(command.magnetNodeId());
            boolean isEmergencyVent = command.mitigationUrgency() == MitigationUrgency.CATASTROPHIC_VENT;
            if (!isStable && !isEmergencyVent) {
                throw new CryoZoneCompromisedException("error.cryo-zone.compromised");
            }
            var job = new CryogenicQuenchMitigationJob(command);
            return Result.success(jobRepository.save(job));
        } catch (CryoZoneCompromisedException e) {
            return Result.failure(ApplicationError.businessRuleViolation("CryoZoneCompromised", e.getMessage()));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("CryogenicQuenchMitigationJob", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("CryogenicQuenchMitigationJob creation", e.getMessage()));
        }
    }
}
