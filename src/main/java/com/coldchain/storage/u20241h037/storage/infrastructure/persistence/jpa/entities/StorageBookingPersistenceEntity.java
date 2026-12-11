package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities;


import com.coldchain.storage.u20241h037.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.embeddable.StorageCapacityPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for storage bookings.
 */
@Entity
@Table(name = "storage_booking")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long roomId;

    @Column(nullable = false)
    private String customerId;

    @Embedded
    private StorageCapacityPersistenceEmbeddable requestedCapacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
