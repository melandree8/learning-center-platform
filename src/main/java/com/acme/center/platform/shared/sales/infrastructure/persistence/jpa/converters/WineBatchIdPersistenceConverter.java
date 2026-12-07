package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.WineBatchId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts wine batch ids between the domain model and persistence column values.
 *
 * @author u202116018
 */
@Converter(autoApply = false)
public class WineBatchIdPersistenceConverter implements AttributeConverter<WineBatchId, Long> {

    @Override
    public Long convertToDatabaseColumn(WineBatchId attribute) {
        return attribute == null ? null : attribute.wineBatchId();
    }

    @Override
    public WineBatchId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new WineBatchId(dbData);
    }
}
