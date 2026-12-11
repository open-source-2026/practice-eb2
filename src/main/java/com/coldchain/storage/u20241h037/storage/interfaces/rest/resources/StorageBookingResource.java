package com.coldchain.storage.u20241h037.storage.interfaces.rest.resources;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

public record StorageBookingResource(

        Long id,
        Long roomId,
        String customerId,
        StorageCapacity requestedCapacity,
        BookingStatus bookingStatus,
        LocalDateTime requestedAt
) {
}
