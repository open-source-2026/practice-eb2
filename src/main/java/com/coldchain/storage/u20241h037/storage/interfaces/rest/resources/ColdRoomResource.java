package com.coldchain.storage.u20241h037.storage.interfaces.rest.resources;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

/**
 * Resource representing a Cold Room in the REST API.
 */
public record ColdRoomResource (

        Long id,
        String roomCode,
        String locationCode,
        StorageCapacity availableCapacity,
        Long activeBookingId
){

}
