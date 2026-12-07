package com.acme.center.platform.shared.sales.application.commandservices;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.domain.model.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202116018.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202116018.shared.application.result.Result;

/**
 * Application command contract for wine order use cases.
 *
 * @author u202116018
 */
public interface WineOrderCommandService {

    /**
     * Handles wine order creation.
     *
     * @param command creation command
     * @return result with created aggregate or error
     */
    Result<WineOrder, ApplicationError> handle(CreateWineOrderCommand command);
}
