package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest;

import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.application.queryservices.HtsMagnetNodeQueryService;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.domain.model.queries.GetAllHtsMagnetNodesQuery;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.resources.HtsMagnetNodeResource;
import com.cfs.sparc.platform.u202116018.plasma.infrastructure.persistence.jpa.repositories.plasma.interfaces.rest.transform.HtsMagnetNodeResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

/**
 * REST controller that exposes HTS magnet node monitoring endpoints.
 *
 * @author u202116018
 */
@RestController
@RequestMapping(value = "/api/v1/hts-magnet-nodes", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "HTS Magnet Nodes", description = "HTS magnet node monitoring endpoints")
public class HtsMagnetNodesController {

    private final HtsMagnetNodeQueryService htsMagnetNodeQueryService;

    public HtsMagnetNodesController(HtsMagnetNodeQueryService htsMagnetNodeQueryService) {
        this.htsMagnetNodeQueryService = htsMagnetNodeQueryService;
    }

    @GetMapping
    @Operation(
            summary = "Get all HTS magnet nodes",
            description = "Retrieves the complete list of HTS magnet nodes currently registered in the plasma stability system."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "HTS magnet nodes retrieved successfully",
                    content = @Content(schema = @Schema(implementation = HtsMagnetNodeResource.class))
            )
    })
    public ResponseEntity<List<HtsMagnetNodeResource>> getAllHtsMagnetNodes(
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var nodes = htsMagnetNodeQueryService.handle(new GetAllHtsMagnetNodesQuery());
        if (nodes.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(nodes.stream()
                .map(HtsMagnetNodeResourceFromEntityAssembler::toResourceFromEntity)
                .toList());
    }
}
