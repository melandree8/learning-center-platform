package com.acme.center.platform.shared.sales.interfaces.rest;

import com.apuwinery.platform.u202116018.sales.application.commandservices.WineOrderCommandService;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.resources.CreateWineOrderResource;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.resources.WineOrderResource;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.transform.CreateWineOrderCommandFromResourceAssembler;
import com.apuwinery.platform.u202116018.sales.interfaces.rest.transform.WineOrderResourceFromEntityAssembler;
import com.apuwinery.platform.u202116018.shared.interfaces.rest.transform.ResponseEntityAssembler;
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
 * REST controller that exposes wine order queue endpoints.
 *
 * @author u202116018
 */
@RestController
@RequestMapping(value = "/api/v1/wine-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Wine Orders", description = "Wine order allocation endpoints")
public class WineOrdersController {

    private final WineOrderCommandService wineOrderCommandService;

    public WineOrdersController(WineOrderCommandService wineOrderCommandService) {
        this.wineOrderCommandService = wineOrderCommandService;
    }

    /**
     * Creates a wine order for an exclusive restaurant allocation.
     *
     * @param resource       request payload
     * @param acceptLanguage optional Accept-Language header
     * @return created wine order resource or error response
     */
    @PostMapping
    @Operation(
            summary = "Create a wine order",
            description = "Registers a prioritized wine order against a ready wine batch."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Wine order created successfully",
                    content = @Content(schema = @Schema(implementation = WineOrderResource.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Wine batch not found"),
            @ApiResponse(responseCode = "422", description = "Wine batch is still fermenting")
    })
    public ResponseEntity<?> createWineOrder(
            @Valid @RequestBody CreateWineOrderResource resource,
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var command = CreateWineOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = wineOrderCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                WineOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
