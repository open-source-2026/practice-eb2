package com.coldchain.storage.u20241h037.storage.domain.model.commands;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

/**
 * Command to create a new storage booking.
 */
public record CreateStorageBookingCommand (

        Long roomId,
        String customerId,
        StorageCapacity requestedCapacity,
        BookingStatus bookingStatus,
        LocalDateTime requestedAt

){
}
