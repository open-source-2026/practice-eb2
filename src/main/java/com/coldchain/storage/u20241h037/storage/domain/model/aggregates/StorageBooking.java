package com.coldchain.storage.u20241h037.storage.domain.model.aggregates;

import com.coldchain.storage.u20241h037.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.u20241h037.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Represents a storage booking in the cold chain storage system.
 */
@Getter
@Setter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {

    private Long id;
    private Long roomId;
    private String customerId;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

    // Constructor with parameters

    public StorageBooking(Long id, Long roomId, String customerId, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.roomId = roomId;
        this.customerId = customerId;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = bookingStatus;
        this.requestedAt = requestedAt;
    }

    // Reconstitute method to create an instance of StorageBooking from existing data

    public static StorageBooking reconstitute(Long id, Long roomId, String customerId, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        return new StorageBooking(id, roomId, customerId, requestedCapacity, bookingStatus, requestedAt);
    }

    // Command

    public StorageBooking(CreateStorageBookingCommand command) {
        this.roomId = command.roomId();
        this.customerId = command.customerId();
        this.requestedCapacity = command.requestedCapacity();
        this.bookingStatus = command.bookingStatus();
        this.requestedAt = command.requestedAt();
    }
}
