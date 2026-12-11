package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.u20241h037.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.converters.StorageCapacityPersistenceConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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

    @Convert(converter = StorageCapacityPersistenceConverter.class)
    @Column(nullable = false)
    private StorageCapacity availableCapacity;

    @Column(nullable = false)
    private Long activeBookingId;
}
