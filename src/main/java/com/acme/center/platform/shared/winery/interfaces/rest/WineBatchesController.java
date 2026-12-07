package com.acme.center.platform.shared.winery.interfaces.rest;

import com.apuwinery.platform.u202116018.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202116018.winery.domain.model.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202116018.winery.interfaces.rest.resources.WineBatchResource;
import com.apuwinery.platform.u202116018.winery.interfaces.rest.transform.WineBatchResourceFromEntityAssembler;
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
 * REST controller that exposes wine batch monitoring endpoints.
 *
 * @author u202116018
 */
@RestController
@RequestMapping(value = "/api/v1/wine-batches", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Batches", description = "Wine batch monitoring endpoints")
public class WineBatchesController {

    private final WineBatchQueryService wineBatchQueryService;

    public WineBatchesController(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    /**
     * Retrieves all registered wine batches.
     *
     * @param acceptLanguage optional Accept-Language header
     * @return collection of wine batch resources
     */
    @GetMapping
    @Operation(
            summary = "Get all wine batches",
            description = "Retrieves the complete list of wine batches currently registered in the monitoring system."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Wine batches retrieved successfully",
                    content = @Content(schema = @Schema(implementation = WineBatchResource.class))
            )
    })
    public ResponseEntity<List<WineBatchResource>> getAllWineBatches(
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var wineBatches = wineBatchQueryService.handle(new GetAllWineBatchesQuery());
        if (wineBatches.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        var resources = wineBatches.stream()
                .map(WineBatchResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
