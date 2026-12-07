package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202116018.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202116018.sales.domain.repositories.WineOrderRepository;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.assemblers.WineOrderPersistenceAssembler;
import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.repositories.WineOrderPersistenceRepository;
import com.apuwinery.platform.u202116018.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the wine order domain port with Spring Data JPA.
 *
 * @author u202116018
 */
@Repository
public class WineOrderRepositoryImpl implements WineOrderRepository {

    private final WineOrderPersistenceRepository wineOrderPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public WineOrderRepositoryImpl(
            WineOrderPersistenceRepository wineOrderPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.wineOrderPersistenceRepository = wineOrderPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<WineOrder> findById(Long id) {
        return wineOrderPersistenceRepository.findById(id)
                .map(WineOrderPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public WineOrder save(WineOrder wineOrder) {
        boolean isNew = wineOrder.getId() == null;
        var savedEntity = wineOrderPersistenceRepository.save(
                WineOrderPersistenceAssembler.toPersistenceFromDomain(wineOrder));
        var savedWineOrder = WineOrderPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedWineOrder.onCreated();
            domainEventPublisher.publishAndClearEvents(savedWineOrder);
        }
        return savedWineOrder;
    }
}
