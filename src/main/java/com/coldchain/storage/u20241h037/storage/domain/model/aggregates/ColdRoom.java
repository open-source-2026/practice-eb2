package com.coldchain.storage.u20241h037.storage.domain.model.aggregates;

import com.coldchain.storage.u20241h037.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;


    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
        this.activeBookingId = activeBookingId;
    }

    public static ColdRoom reconstitute(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        return new ColdRoom(id, roomCode, locationCode, availableCapacity, activeBookingId);
    }

}
