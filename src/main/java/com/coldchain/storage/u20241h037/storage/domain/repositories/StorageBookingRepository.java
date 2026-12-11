package com.coldchain.storage.u20241h037.storage.domain.repositories;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;

import java.util.Optional;

public interface StorageBookingRepository {

    // identificador de la tabla o identificar del aggregate

    StorageBooking save(StorageBooking storageBooking);

    boolean existsById(Long id);

    Optional<StorageBooking> findStorageBookingById(Long id);

}
