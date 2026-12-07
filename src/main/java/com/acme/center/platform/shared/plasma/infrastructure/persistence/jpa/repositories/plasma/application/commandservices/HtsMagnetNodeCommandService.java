package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.application.commandservices;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.CreateHtsMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.RegisterMitigationOnMagnetNodeCommand;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.commands.SeedHtsMagnetNodesCommand;
import com.cfs.sparc.platform.u202116018.shared.application.result.ApplicationError;
import com.cfs.sparc.platform.u202116018.shared.application.result.Result;

/**
 * Application command contract for HTS magnet node use cases.
 *
 * @author u202116018
 */
public interface HtsMagnetNodeCommandService {
    Result<HtsMagnetNode, ApplicationError> handle(CreateHtsMagnetNodeCommand command);
    void handle(SeedHtsMagnetNodesCommand command);
    Result<HtsMagnetNode, ApplicationError> handle(RegisterMitigationOnMagnetNodeCommand command);
}
