package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.adapters;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.aggregates.HtsMagnetNode;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.repositories.HtsMagnetNodeRepository;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.assemblers.HtsMagnetNodePersistenceAssembler;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.repositories.HtsMagnetNodePersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the HTS magnet node domain port with Spring Data JPA.
 *
 * @author u202116018
 */
@Repository
public class HtsMagnetNodeRepositoryImpl implements HtsMagnetNodeRepository {

    private final HtsMagnetNodePersistenceRepository htsMagnetNodePersistenceRepository;

    public HtsMagnetNodeRepositoryImpl(HtsMagnetNodePersistenceRepository htsMagnetNodePersistenceRepository) {
        this.htsMagnetNodePersistenceRepository = htsMagnetNodePersistenceRepository;
    }

    @Override
    public Optional<HtsMagnetNode> findById(Long id) {
        return htsMagnetNodePersistenceRepository.findById(id).map(HtsMagnetNodePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<HtsMagnetNode> findAll() {
        return htsMagnetNodePersistenceRepository.findAll().stream()
                .map(HtsMagnetNodePersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public HtsMagnetNode save(HtsMagnetNode magnetNode) {
        var saved = htsMagnetNodePersistenceRepository.save(HtsMagnetNodePersistenceAssembler.toPersistenceFromDomain(magnetNode));
        return HtsMagnetNodePersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public boolean existsAny() {
        return htsMagnetNodePersistenceRepository.count() > 0;
    }

    @Override
    public boolean existsByCryoZoneSerialNumber(String cryoZoneSerialNumber) {
        return htsMagnetNodePersistenceRepository.existsByCryoZoneSerialNumber(cryoZoneSerialNumber);
    }
}
