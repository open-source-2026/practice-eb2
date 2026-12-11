package com.coldchain.storage.u20241h037.storage.interfaces.rest;

import com.coldchain.storage.u20241h037.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.coldchain.storage.u20241h037.storage.application.commandservices.StorageBookingCommandService;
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

    public StorageBookingController(StorageBookingCommandService storageBookingCommandService) {
        this.storageBookingCommandService = storageBookingCommandService;
    }

    @PostMapping
    public ResponseEntity<?> createStorageBooking(@RequestBody CreateStorageBookingResource resource) {

        var createStorageCommand = CreateStorageBookingCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = storageBookingCommandService.handle(createStorageCommand);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                StorageBookingResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );

    }


}
