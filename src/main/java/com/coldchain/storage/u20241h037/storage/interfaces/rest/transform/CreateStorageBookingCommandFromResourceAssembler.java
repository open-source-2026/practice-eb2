package com.coldchain.storage.u20241h037.storage.interfaces.rest.transform;

import com.coldchain.storage.u20241h037.storage.domain.model.commands.CreateStorageBookingCommand;

/**
 * Assembler class to transform CreateStorageBookingCommand resources into CreateStorageBookingCommand entities.
 */
public class CreateStorageBookingCommandFromResourceAssembler {

    /**
     * Transforms a CreateStorageBookingCommand resource into a CreateStorageBookingCommand entity.
     *
     * @param resource the CreateStorageBookingCommand resource to transform
     * @return the transformed CreateStorageBookingCommand entity
     */
    public static CreateStorageBookingCommand toCommandFromResource(CreateStorageBookingCommand resource) {
        return new CreateStorageBookingCommand(
                resource.roomId(),
                resource.customerId(),
                resource.requestedCapacity(),
                resource.bookingStatus(),
                resource.requestedAt()
        );
    }
}
