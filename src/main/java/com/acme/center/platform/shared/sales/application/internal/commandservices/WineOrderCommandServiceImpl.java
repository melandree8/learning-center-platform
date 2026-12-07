package com.acme.center.platform.shared.sales.application.internal.commandservices;

import com.apuwinery.platform.u202116018.sales.application.commandservices.WineOrderCommandService;
import com.apuwinery.platform.u202116018.sales.application.internal.outboundservices.acl.ExternalWineBatchService;
import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.domain.model.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202116018.sales.domain.repositories.WineOrderRepository;
import com.apuwinery.platform.u202116018.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202116018.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes wine order commands.
 *
 * @author u202116018
 */
@Service
public class WineOrderCommandServiceImpl implements WineOrderCommandService {

    private final WineOrderRepository wineOrderRepository;
    private final ExternalWineBatchService externalWineBatchService;

    public WineOrderCommandServiceImpl(
            WineOrderRepository wineOrderRepository,
            ExternalWineBatchService externalWineBatchService) {
        this.wineOrderRepository = wineOrderRepository;
        this.externalWineBatchService = externalWineBatchService;
    }

    @Override
    public Result<WineOrder, ApplicationError> handle(CreateWineOrderCommand command) {
        try {
            if (!externalWineBatchService.existsWineBatch(command.wineBatchId())) {
                return Result.failure(ApplicationError.notFound("WineBatch", command.wineBatchId().toString()));
            }
            if (!externalWineBatchService.isWineBatchReady(command.wineBatchId())) {
                return Result.failure(ApplicationError.businessRuleViolation(
                        "WineBatch ripening",
                        "error.wine-batch.fermenting"));
            }
            var wineOrder = new WineOrder(command);
            var savedWineOrder = wineOrderRepository.save(wineOrder);
            return Result.success(savedWineOrder);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("WineOrder", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("WineOrder creation", e.getMessage()));
        }
    }
}
