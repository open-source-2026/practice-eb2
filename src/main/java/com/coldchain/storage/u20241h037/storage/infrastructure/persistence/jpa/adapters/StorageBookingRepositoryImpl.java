package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.u20241h037.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler.StorageBookingPersistenceAssembler;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingRepositoryImpl(
            StorageBookingPersistenceRepository storageBookingPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.storageBookingPersistenceRepository = storageBookingPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        var savedEntity = storageBookingPersistenceRepository.save(
                StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking));
        var savedBooking = StorageBookingPersistenceAssembler.toDomainFromPersistence(savedEntity);
        domainEventPublisher.publishAndClearEvents(storageBooking);
        return savedBooking;
    }

    @Override
    public boolean existsById(Long id) {
        return storageBookingPersistenceRepository.existsById(id);
    }

    @Override
    public Optional<StorageBooking> findStorageBookingById(Long id) {
        return storageBookingPersistenceRepository.findById(id)
                .map(StorageBookingPersistenceAssembler::toDomainFromPersistence);
    }
}
