package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.repositories;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities.HtsMagnetNodePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for HTS magnet node persistence entities.
 *
 * @author u202116018
 */
@Repository
public interface HtsMagnetNodePersistenceRepository extends JpaRepository<HtsMagnetNodePersistenceEntity, Long> {
    boolean existsByCryoZoneSerialNumber(String cryoZoneSerialNumber);
}
