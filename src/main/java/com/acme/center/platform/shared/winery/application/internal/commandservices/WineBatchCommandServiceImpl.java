package com.acme.center.platform.shared.winery.application.internal.commandservices;

import com.apuwinery.platform.u202116018.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202116018.shared.application.result.Result;
import com.apuwinery.platform.u202116018.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.RegisterOrderOnWineBatchCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.commands.SeedWineBatchesCommand;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202116018.winery.domain.repositories.WineBatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application service that executes wine batch commands.
 *
 * @author u202116018
 */
@Service
public class WineBatchCommandServiceImpl implements WineBatchCommandService {

    private final WineBatchRepository wineBatchRepository;

    public WineBatchCommandServiceImpl(WineBatchRepository wineBatchRepository) {
        this.wineBatchRepository = wineBatchRepository;
    }

    @Override
    public Result<WineBatch, ApplicationError> handle(CreateWineBatchCommand command) {
        try {
            var batchCode = new BatchCode(command.batchCode());
            if (wineBatchRepository.existsByBatchCode(batchCode)) {
                return Result.failure(ApplicationError.conflict(
                        "WineBatch",
                        "A wine batch with code '%s' already exists".formatted(batchCode.value())));
            }
            var wineBatch = new WineBatch(command);
            return Result.success(wineBatchRepository.save(wineBatch));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("WineBatch", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("WineBatch creation", e.getMessage()));
        }
    }

    @Override
    public void handle(SeedWineBatchesCommand command) {
        if (wineBatchRepository.existsAny()) {
            return;
        }
        var seedBatches = List.of(
                new CreateWineBatchCommand("APU-BATCH-00011", 350, 3.50, 4.25),
                new CreateWineBatchCommand("APU-BATCH-00032", 120, 3.60, 4.80),
                new CreateWineBatchCommand("APU-BATCH-00064", 800, 3.82, 5.10),
                new CreateWineBatchCommand("APU-BATCH-00128", 450, 3.45, 3.15)
        );
        seedBatches.forEach(seedCommand -> wineBatchRepository.save(new WineBatch(seedCommand)));
    }

    @Override
    @Transactional
    public Result<WineBatch, ApplicationError> handle(RegisterOrderOnWineBatchCommand command) {
        try {
            var wineBatchOptional = wineBatchRepository.findById(command.wineBatchId());
            if (wineBatchOptional.isEmpty()) {
                return Result.failure(ApplicationError.notFound("WineBatch", command.wineBatchId().toString()));
            }
            var wineBatch = wineBatchOptional.get();
            if (wineBatch.hasAlreadyRegisteredOrder(command.orderId())) {
                return Result.success(wineBatch);
            }
            wineBatch.registerOrderPlacement(command.orderId(), command.criticalOrder());
            return Result.success(wineBatchRepository.save(wineBatch));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("WineBatch", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("WineBatch order registration", e.getMessage()));
        }
    }
}
