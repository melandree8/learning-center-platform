package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.repositories;

import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202116018.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for wine batch persistence entities.
 *
 * @author u202116018
 */
@Repository
public interface WineBatchPersistenceRepository extends JpaRepository<WineBatchPersistenceEntity, Long> {

    /**
     * Checks whether a batch code already exists.
     *
     * @param batchCode batch code value object
     * @return {@code true} when present
     */
    @Query("select count(batch) > 0 from WineBatchPersistenceEntity batch where batch.batchCode = :batchCode")
    boolean existsByBatchCode(@Param("batchCode") BatchCode batchCode);
}
