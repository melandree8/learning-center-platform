package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.repositories;

import com.apuwinery.platform.u202116018.sales.infrastructure.persistence.jpa.entities.WineOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for wine order persistence entities.
 *
 * @author u202116018
 */
@Repository
public interface WineOrderPersistenceRepository extends JpaRepository<WineOrderPersistenceEntity, Long> {
}
