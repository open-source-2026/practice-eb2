package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.embeddable.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
        // Private constructor to prevent instantiation
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) return null;

        var availableCapacity = new StorageCapacity(
                entity.getAvailableCapacity().getAmount(),
                entity.getAvailableCapacity().getUnit()
        );

        return ColdRoom.reconstitute(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                availableCapacity,
                entity.getActiveBookingId()
        );
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom domain) {

        if (domain == null) return null;

        var availableCapacity = new StorageCapacityPersistenceEmbeddable(
                domain.getAvailableCapacity().amount(),
                domain.getAvailableCapacity().unit()
        );

        ColdRoomPersistenceEntity entity = new ColdRoomPersistenceEntity();
        entity.setId(domain.getId());
        entity.setRoomCode(domain.getRoomCode());
        entity.setLocationCode(domain.getLocationCode());
        entity.setAvailableCapacity(availableCapacity);
        entity.setActiveBookingId(domain.getActiveBookingId());

        return entity;
    }
}
