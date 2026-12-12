package com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest;

import com.bulkflow.supply.platform.u20261d993.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.u20261d993.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.u20261d993.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/material-silos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Material silo endpoints")
public class MaterialSiloController {

    private final MaterialSiloQueryService queryService;

    public MaterialSiloController(MaterialSiloQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping
    @Operation(summary = "List all material silos")
    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        var silos = queryService.handle(new GetAllMaterialSilosQuery());
        var resources = silos.stream().map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(resources);
    }
}
