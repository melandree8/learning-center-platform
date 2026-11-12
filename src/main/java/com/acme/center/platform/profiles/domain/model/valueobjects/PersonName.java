package com.acme.center.platform.profiles.domain.model.valueobjects;

/**
 * PersonName Value Object.
 */
public record PersonName(String firstName, String lastName) {

    public String getFullName() {
        return "%s %s".formatted(firstName, lastName);
    }

    public PersonName {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("validation.person-name.first-name.blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("validation.person-name.last-name.blank");
        }
    }
}