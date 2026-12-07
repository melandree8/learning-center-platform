package com.acme.center.platform.shared.control.interfaces.rest.resources;

/**
 * REST resource representing a mitigation job without auditing attributes.
 *
 * @author u202116018
 */
public record CryogenicQuenchMitigationJobResource(
        Long id,
        Long magnetNodeId,
        String heliumInjectionScript,
        String mitigationUrgency,
        String triggeredAt) {
}
