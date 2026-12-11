package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.u20241h037.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.embeddable.StorageCapacityPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "cold_room")
@Getter
@Setter
@NoArgsConstructor
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private String roomCode;

    @Column(nullable = false)
    private String locationCode;


    @Embedded
    @Column(nullable = false)
    private StorageCapacityPersistenceEmbeddable availableCapacity;

    @Column(nullable = false)
    private Long activeBookingId;
}
