package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.embeddable.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

/**
 * Assembler class for converting between StorageBooking domain objects and their persistence representations.
 */
public class StorageBookingPersistenceAssembler {

    private StorageBookingPersistenceAssembler() {
        // Private constructor to prevent instantiation
    }

    public static StorageBooking toDomainFromPersistence(StorageBookingPersistenceEntity entity) {
        if (entity == null) return null;

        var requestedCapacity = new StorageCapacity(
                entity.getRequestedCapacity().getAmount(),
                entity.getRequestedCapacity().getUnit()
        );

        return StorageBooking.reconstitute(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerId(),
                requestedCapacity,
                entity.getBookingStatus(),
                entity.getRequestedAt()
        );
    }

    public static StorageBookingPersistenceEntity toPersistenceFromDomain(StorageBooking domain) {
        if (domain == null) return null;

        var requestedCapacity = new StorageCapacityPersistenceEmbeddable(
                domain.getRequestedCapacity().amount(),
                domain.getRequestedCapacity().unit()
        );

        StorageBookingPersistenceEntity entity = new StorageBookingPersistenceEntity();
        entity.setId(domain.getId());
        entity.setRoomId(domain.getRoomId());
        entity.setCustomerId(domain.getCustomerId());
        entity.setRequestedCapacity(requestedCapacity);
        entity.setBookingStatus(domain.getBookingStatus());
        entity.setRequestedAt(domain.getRequestedAt());

        return entity;
    }



}
