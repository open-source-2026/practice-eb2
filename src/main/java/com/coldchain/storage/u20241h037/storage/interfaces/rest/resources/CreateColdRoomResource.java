package com.coldchain.storage.u20241h037.storage.interfaces.rest.resources;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

/**
 * Resource used for creating a new cold room.
 */
public record CreateColdRoomResource (

        String roomCode,
        String locationCode,
        StorageCapacity availableCapacity,
        Long activeBookingId
){

}
