package com.coldchain.storage.u20241h037.storage.interfaces.rest;

import com.coldchain.storage.u20241h037.storage.application.querieservices.ColdRoomQueryService;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetAllColdRoomQuery;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller for managing cold rooms.
 */
@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Cold Room Management", description = "Operations related to cold room management")
public class ColdRoomController {

    private final ColdRoomQueryService coldRoomQueryService;

    public ColdRoomController(ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomQueryService = coldRoomQueryService;
    }


    /**
     * Retrieves all cold rooms.
     *
     * @return a ResponseEntity containing a list of ColdRoomResource objects
     */
    @GetMapping
    @Operation(summary = "Retrieve all cold rooms", description = "Fetches a list of all cold rooms in the system.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved the list of cold rooms.")
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {

        var coldRooms = coldRoomQueryService.handle(new GetAllColdRoomQuery());
        var coldRoomResources = coldRooms.stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(coldRoomResources);
    }
}
