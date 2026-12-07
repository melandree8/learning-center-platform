package com.acme.center.platform.shared.winery.application.commandservices;

import com.apuwinery.platform.u202116018.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202116018.shared.application.result.Result;
import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.RegisterOrderOnWineBatchCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.SeedWineBatchesCommand;

/**
 * Application command contract for wine batch use cases.
 *
 * @author u202116018
 */
public interface WineBatchCommandService {

    /**
     * Handles wine batch creation.
     *
     * @param command creation command
     * @return result with created aggregate or error
     */
    Result<WineBatch, ApplicationError> handle(CreateWineBatchCommand command);

    /**
     * Handles automatic seeding of base wine batches.
     *
     * @param command seed command
     */
    void handle(SeedWineBatchesCommand command);

    /**
     * Handles registration of an order placement against a wine batch.
     *
     * @param command register-order command
     * @return result with updated aggregate or error
     */
    Result<WineBatch, ApplicationError> handle(RegisterOrderOnWineBatchCommand command);
}
