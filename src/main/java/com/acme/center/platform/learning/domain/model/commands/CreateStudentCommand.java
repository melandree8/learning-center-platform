package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to create a student
 */
public record CreateStudentCommand(String firstName, String lastName, String email, String street, String number, String city, String postalCode, String country) {
    public CreateStudentCommand {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("validation.student.first-name.blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("validation.student.last-name.blank");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("validation.student.email.blank");
        }
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("validation.student.street.blank");
        }
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("validation.student.number.blank");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("validation.student.city.blank");
        }
        if (postalCode == null || postalCode.isBlank()) {
            throw new IllegalArgumentException("validation.student.postal-code.blank");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("validation.student.country.blank");
        }
    }
}
