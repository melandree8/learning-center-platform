package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202116018.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202116018.winery.domain.repositories.WineBatchRepository;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.assemblers.WineBatchPersistenceAssembler;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.repositories.WineBatchPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the wine batch domain port with Spring Data JPA.
 *
 * @author u202116018
 */
@Repository
public class WineBatchRepositoryImpl implements WineBatchRepository {

    private final WineBatchPersistenceRepository wineBatchPersistenceRepository;

    public WineBatchRepositoryImpl(WineBatchPersistenceRepository wineBatchPersistenceRepository) {
        this.wineBatchPersistenceRepository = wineBatchPersistenceRepository;
    }

    @Override
    public Optional<WineBatch> findById(Long id) {
        return wineBatchPersistenceRepository.findById(id)
                .map(WineBatchPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WineBatch> findAll() {
        return wineBatchPersistenceRepository.findAll().stream()
                .map(WineBatchPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public WineBatch save(WineBatch wineBatch) {
        var savedEntity = wineBatchPersistenceRepository.save(
                WineBatchPersistenceAssembler.toPersistenceFromDomain(wineBatch));
        return WineBatchPersistenceAssembler.toDomainFromPersistence(savedEntity);
    }

    @Override
    public boolean existsAny() {
        return wineBatchPersistenceRepository.count() > 0;
    }

    @Override
    public boolean existsByBatchCode(BatchCode batchCode) {
        return wineBatchPersistenceRepository.existsByBatchCode(batchCode);
    }
}
