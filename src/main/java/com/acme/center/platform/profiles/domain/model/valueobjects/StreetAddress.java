package com.acme.center.platform.profiles.domain.model.valueobjects;

/**
 * StreetAddress Value Object.
 */
public record StreetAddress(
        String street,
        String number,
        String city,
        String postalCode,
        String country) {

    public StreetAddress(String street, String city, String postalCode, String country) {
        this(street, null, city, postalCode, country);
    }

    public String getStreetAddress() {
        return "%s %s, %s, %s, %s".formatted(street, number, city, postalCode, country);
    }

    public StreetAddress {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("validation.street-address.street.blank");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("validation.street-address.city.blank");
        }
        if (postalCode == null || postalCode.isBlank()) {
            throw new IllegalArgumentException("validation.street-address.postal-code.blank");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("validation.street-address.country.blank");
        }
    }
}