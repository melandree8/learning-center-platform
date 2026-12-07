package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.OrderedAt;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.LocalDateTime;

/**
 * Converts ordered-at timestamps between the domain model and persistence column values.
 *
 * @author u202116018
 */
@Converter(autoApply = false)
public class OrderedAtPersistenceConverter implements AttributeConverter<OrderedAt, LocalDateTime> {

    @Override
    public LocalDateTime convertToDatabaseColumn(OrderedAt attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public OrderedAt convertToEntityAttribute(LocalDateTime dbData) {
        return dbData == null ? null : new OrderedAt(dbData);
    }
}
