package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.u20241h037.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler.StorageBookingPersistenceAssembler;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;

public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingRepositoryImpl(StorageBookingPersistenceRepository storageBookingPersistenceRepository, DomainEventPublisher domainEventPublisher) {
        this.storageBookingPersistenceRepository = storageBookingPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking){
        var saved = storageBookingPersistenceRepository.save(StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking));
        var savedStorageBooking = StorageBookingPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(storageBooking);
        return savedStorageBooking;
    }

    @Override
    public boolean existsById(Long id){
        return storageBookingPersistenceRepository.existsById(id);
    }

}
