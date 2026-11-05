package com.acme.center.platform.learning.infrastructure.persistence.jpa.entities;

import com.acme.center.platform.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for courses.
 */
@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
public class CoursePersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;
}
