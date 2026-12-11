package com.coldchain.storage.u20241h037.storage.interfaces.rest.transform;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.interfaces.rest.resources.ColdRoomResource;

public class ColdRoomResourceFromEntityAssembler {

    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {

        return new ColdRoomResource(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                entity.getAvailableCapacity(),
                entity.getActiveBookingId()
        );
    }
}
