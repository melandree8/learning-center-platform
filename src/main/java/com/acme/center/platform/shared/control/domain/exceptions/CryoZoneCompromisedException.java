package com.acme.center.platform.shared.control.domain.exceptions;

/**
 * Domain exception raised when a cryogenic zone magnet node is compromised
 * and cannot accept a non-emergency mitigation job.
 *
 * @author u202116018
 */
public class CryoZoneCompromisedException extends RuntimeException {

    /**
     * Creates a new cryo-zone compromised exception.
     *
     * @param message localized message key or detail
     */
    public CryoZoneCompromisedException(String message) {
        super(message);
    }
}
