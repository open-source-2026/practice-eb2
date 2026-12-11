package com.coldchain.storage.u20241h037.storage.interfaces.rest.resources;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

public record CreateStorageBookingResource (

        Long roomId,
        String customerId,
        StorageCapacity requestedCapacity,
        // BookingStatus bookingStatus, // This field is commented out as it may not be needed during the creation of a booking
        LocalDateTime requestedAt

) {

}
