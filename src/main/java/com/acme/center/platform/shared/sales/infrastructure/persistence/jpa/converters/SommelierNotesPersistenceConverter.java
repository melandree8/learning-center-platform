package com.acme.center.platform.shared.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202116018.sales.domain.model.valueobjects.SommelierNotes;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts sommelier notes between the domain model and persistence column values.
 *
 * @author u202116018
 */
@Converter(autoApply = false)
public class SommelierNotesPersistenceConverter implements AttributeConverter<SommelierNotes, String> {

    @Override
    public String convertToDatabaseColumn(SommelierNotes attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public SommelierNotes convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new SommelierNotes(dbData);
    }
}
