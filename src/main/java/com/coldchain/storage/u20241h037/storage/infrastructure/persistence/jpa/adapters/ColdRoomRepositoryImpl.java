package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.u20241h037.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.assembler.ColdRoomPersistenceAssembler;
import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Implementation of the {@link ColdRoomRepository} interface using JPA for persistence.
 * This class is responsible for saving and retrieving ColdRoom aggregates from the database.
 */
@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository coldRoomPersistenceRepository, DomainEventPublisher domainEventPublisher) {
        this.coldRoomPersistenceRepository = coldRoomPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }


    /**
     * Retrieves all ColdRoom aggregates from the database.
     *
     * @return a list of ColdRoom aggregates
     */
    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    /**
     * Saves a ColdRoom aggregate to the database and publishes any domain events associated with it.
     *
     * @param coldRoom the ColdRoom aggregate to be saved
     * @return the saved ColdRoom aggregate
     */
    @Override
    public ColdRoom save(ColdRoom coldRoom) {

        var saved = coldRoomPersistenceRepository.save(ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom));
        var savedColdRoom = ColdRoomPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(coldRoom);
        return savedColdRoom;
    }


}
