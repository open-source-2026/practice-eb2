package com.coldchain.storage.u20241h037.storage.interfaces.rest.transform;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.resources.StorageBookingResource;

/**
 * Assembler class to transform StorageBooking entities into StorageBookingResource representations.
 */
public class StorageBookingResourceFromEntityAssembler {

    public static StorageBookingResource toResourceFromEntity(StorageBooking entity) {
        return new StorageBookingResource(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerId(),
                entity.getRequestedCapacity(),
                entity.getBookingStatus(),
                entity.getRequestedAt()
        );
    }
}
