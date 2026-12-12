package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20261d993.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.bulkflow.supply.platform.u20261d993.supply.application.commandservices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Dispatch order endpoints")
public class DispatchOrderController {

    private final DispatchOrderCommandService commandService;

    public DispatchOrderController(DispatchOrderCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    @Operation(summary = "Create a dispatch order", description = "Returns 201 with the order, or 400/404/409/422")
    public ResponseEntity<?> createDispatchOrder(@Valid @RequestBody CreateDispatchOrderResource resource) {
        var command = CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = commandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DispatchOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
