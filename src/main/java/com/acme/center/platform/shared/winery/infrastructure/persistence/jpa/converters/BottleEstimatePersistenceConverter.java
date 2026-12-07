package com.acme.center.platform.shared.winery.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202116018.winery.domain.model.valueobjects.BottleEstimate;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts bottle estimates between the domain model and persistence column values.
 *
 * @author u202116018
 */
@Converter(autoApply = false)
public class BottleEstimatePersistenceConverter implements AttributeConverter<BottleEstimate, Integer> {

    @Override
    public Integer convertToDatabaseColumn(BottleEstimate attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public BottleEstimate convertToEntityAttribute(Integer dbData) {
        return dbData == null ? null : new BottleEstimate(dbData);
    }
}
