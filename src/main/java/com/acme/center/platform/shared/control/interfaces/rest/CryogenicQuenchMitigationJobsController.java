package com.acme.center.platform.shared.control.interfaces.rest;

import com.cfs.sparc.platform.u202116018.control.application.commandservices.CryogenicQuenchMitigationJobCommandService;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.resources.CreateCryogenicQuenchMitigationJobResource;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.resources.CryogenicQuenchMitigationJobResource;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.transform.CreateCryogenicQuenchMitigationJobCommandFromResourceAssembler;
import com.cfs.sparc.platform.u202116018.control.interfaces.rest.transform.CryogenicQuenchMitigationJobResourceFromEntityAssembler;
import com.cfs.sparc.platform.u202116018.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller that exposes cryogenic quench mitigation job endpoints.
 *
 * @author u202116018
 */
@RestController
@RequestMapping(value = "/api/v1/cryogenic-quench-mitigation-jobs", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Cryogenic Quench Mitigation Jobs", description = "Cryogenic quench mitigation job endpoints")
public class CryogenicQuenchMitigationJobsController {

    private final CryogenicQuenchMitigationJobCommandService jobCommandService;

    public CryogenicQuenchMitigationJobsController(CryogenicQuenchMitigationJobCommandService jobCommandService) {
        this.jobCommandService = jobCommandService;
    }

    @PostMapping
    @Operation(
            summary = "Create a cryogenic quench mitigation job",
            description = "Registers a prioritized cryogenic quench mitigation job against an HTS magnet node."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Mitigation job created successfully",
                    content = @Content(schema = @Schema(implementation = CryogenicQuenchMitigationJobResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "HTS magnet node not found"),
            @ApiResponse(responseCode = "422", description = "Cryo zone compromised / quench risk detected")
    })
    public ResponseEntity<?> createJob(
            @Valid @RequestBody CreateCryogenicQuenchMitigationJobResource resource,
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var command = CreateCryogenicQuenchMitigationJobCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = jobCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                CryogenicQuenchMitigationJobResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
