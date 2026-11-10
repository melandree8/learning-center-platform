package com.acme.center.platform.learning.domain.model.commands;

/**
 * Command to create a Student record for a profile that already exists.
 */
public record CreateStudentByProfileIdCommand(Long profileId) {
}