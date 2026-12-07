package com.acme.center.platform.shared.control.application.commandservices;

import com.cfs.sparc.platform.u202116018.control.domain.model.aggregates.CryogenicQuenchMitigationJob;
import com.cfs.sparc.platform.u202116018.control.domain.model.commands.CreateCryogenicQuenchMitigationJobCommand;
import com.cfs.sparc.platform.u202116018.shared.application.result.ApplicationError;
import com.cfs.sparc.platform.u202116018.shared.application.result.Result;

/**
 * Application command contract for cryogenic quench mitigation job use cases.
 *
 * @author u202116018
 */
public interface CryogenicQuenchMitigationJobCommandService {
    Result<CryogenicQuenchMitigationJob, ApplicationError> handle(CreateCryogenicQuenchMitigationJobCommand command);
}
