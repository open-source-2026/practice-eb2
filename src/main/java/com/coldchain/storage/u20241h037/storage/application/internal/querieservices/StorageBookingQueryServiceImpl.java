package com.coldchain.storage.u20241h037.storage.application.internal.querieservices;

import com.coldchain.storage.u20241h037.storage.application.queryservices.StorageBookingQueryService;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetStorageBookingByIdQuery;
import com.coldchain.storage.u20241h037.storage.domain.repositories.StorageBookingRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StorageBookingQueryServiceImpl implements StorageBookingQueryService {

    private final StorageBookingRepository storageBookingRepository;

    public StorageBookingQueryServiceImpl(StorageBookingRepository storageBookingRepository) {
        this.storageBookingRepository = storageBookingRepository;
    }

    @Override
    public Optional<StorageBooking> handle(GetStorageBookingByIdQuery query) {
        if (query == null || query.id() == null) {
            return Optional.empty();
        }
        return storageBookingRepository.findStorageBookingById(query.id());
    }
}
