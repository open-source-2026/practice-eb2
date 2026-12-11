package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
        // Private constructor to prevent instantiation
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) return null;

        return ColdRoom.reconstitute(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                entity.getAvailableCapacity(),
                entity.getActiveBookingId()
        );
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom domain) {

        if (domain == null) return null;

        ColdRoomPersistenceEntity entity = new ColdRoomPersistenceEntity();
        entity.setId(domain.getId());
        entity.setRoomCode(domain.getRoomCode());
        entity.setLocationCode(domain.getLocationCode());
        entity.setAvailableCapacity(domain.getAvailableCapacity());
        entity.setActiveBookingId(domain.getActiveBookingId());

        return entity;
    }
}
