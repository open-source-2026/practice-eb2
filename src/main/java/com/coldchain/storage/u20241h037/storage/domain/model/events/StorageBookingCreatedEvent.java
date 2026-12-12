package com.coldchain.storage.u20241h037.storage.domain.model.events;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

/**
 * Domain event raised after a storage booking has been persisted.
 */
public record StorageBookingCreatedEvent(
        Long bookingId,
        Long roomId,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt
) {
    public StorageBookingCreatedEvent {
        if (bookingId == null || bookingId <= 0) {
            throw new IllegalArgumentException("bookingId must be positive");
        }
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("roomId must be positive");
        }
        if (requestedCapacity == null) {
            throw new IllegalArgumentException("requestedCapacity cannot be null");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("requestedAt cannot be null");
        }
    }
}
