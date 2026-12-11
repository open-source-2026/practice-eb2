package com.coldchain.storage.u20241h037.storage.interfaces.rest;

import com.coldchain.storage.u20241h037.shared.application.result.ApplicationError;
import com.coldchain.storage.u20241h037.shared.application.result.Result;
import com.coldchain.storage.u20241h037.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.coldchain.storage.u20241h037.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.u20241h037.storage.application.queryservices.StorageBookingQueryService;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetStorageBookingByIdQuery;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.resources.CreateStorageBookingResource;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.transform.CreateStorageBookingCommandFromResourceAssembler;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.transform.StorageBookingResourceFromEntityAssembler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/storage-bookings", produces = APPLICATION_JSON_VALUE)
public class StorageBookingController {

    private final StorageBookingCommandService storageBookingCommandService;
    private final StorageBookingQueryService storageBookingQueryService;

    public StorageBookingController(
            StorageBookingCommandService storageBookingCommandService,
            StorageBookingQueryService storageBookingQueryService) {
        this.storageBookingCommandService = storageBookingCommandService;
        this.storageBookingQueryService = storageBookingQueryService;
    }

    @PostMapping
    public ResponseEntity<?> createStorageBooking(
            @RequestBody CreateStorageBookingResource resource) {
        var command = CreateStorageBookingCommandFromResourceAssembler.toCommandFromResource(resource);

        var result = storageBookingCommandService.handle(command)
                .flatMap(id -> storageBookingQueryService
                        .handle(new GetStorageBookingByIdQuery(id))
                        .<Result<StorageBooking, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(
                                ApplicationError.notFound("StorageBooking", id.toString())
                        )));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                StorageBookingResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
