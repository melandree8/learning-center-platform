package com.acme.center.platform.learning.infrastructure.persistence.jpa.assemblers;

import com.acme.center.platform.learning.domain.model.aggregates.Course;
import com.acme.center.platform.learning.infrastructure.persistence.jpa.entities.CoursePersistenceEntity;

/**
 * Static assembler between course domain and persistence representations.
 */
public final class CoursePersistenceAssembler {

    private CoursePersistenceAssembler() {
    }

    public static Course toDomainFromPersistence(CoursePersistenceEntity entity) {
        if (entity == null) return null;
        return Course.reconstitute(entity.getId(), entity.getTitle(), entity.getDescription());
    }

    public static CoursePersistenceEntity toPersistenceFromDomain(Course course) {
        if (course == null) return null;
        var entity = new CoursePersistenceEntity();
        if (course.getId() != null) {
            entity.setId(course.getId());
        }
        entity.setTitle(course.getTitle());
        entity.setDescription(course.getDescription());
        return entity;
    }
}
