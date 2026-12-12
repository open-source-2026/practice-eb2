package com.coldchain.storage.u20241h037.storage.application.internal.eventhandlers;

import com.coldchain.storage.u20241h037.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.u20241h037.storage.domain.repositories.ColdRoomRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Updates the cold room in response to a persisted storage booking.
 */
@Component
public class StorageBookingCreatedEventHandler {

    private final ColdRoomRepository coldRoomRepository;

    public StorageBookingCreatedEventHandler(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    /**
     * Synchronous listener so the room update participates in the booking transaction.
     */
//    @EventListener
//    public void on(StorageBookingCreatedEvent event) {
//        var coldRoom = coldRoomRepository.findById(event.roomId())
//                .orElseThrow(() -> new IllegalStateException(
//                        "Cold room not found: " + event.roomId()));
//
//        // A redelivered event for the same booking must not subtract capacity twice.
//        if (event.bookingId().equals(coldRoom.getActiveBookingId())) {
//            return;
//        }
//
//        coldRoom.reserveForBooking(event.bookingId(), event.requestedCapacity());
//        coldRoomRepository.save(coldRoom);
//    }
}