package com.coldchain.storage.u20241h037.storage.application.internal.eventhandlers;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.u20241h037.storage.domain.repositories.ColdRoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the database with initial cold room data when the application starts.
 */
@Component
public class ColdRoomDataSeeder {

    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomDataSeeder(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedColdRooms(ApplicationReadyEvent event) {

        if(!coldRoomRepository.findAll().isEmpty()) {
            return; // Data already seeded
        }

        List<ColdRoom> coldRooms = List.of(
                new ColdRoom(null, "CC-420001", "LIM01", new StorageCapacity(new BigDecimal("12000"), "KG"), null),
                new ColdRoom(null, "CC-420002", "LIM02", new StorageCapacity(new BigDecimal("85.5"), "TON"), null),
                new ColdRoom(null, "CC-420003", "LIM03", new StorageCapacity(new BigDecimal("0"), "KG"), null),
                new ColdRoom(null, "CC-420004", "LIM04", new StorageCapacity(new BigDecimal("6450.75"), "KG"), null)
        );

        coldRooms.forEach(coldRoomRepository::save);


    }


}
