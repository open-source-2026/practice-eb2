package com.coldchain.storage.u20241h037.storage.application.queryservices;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetStorageBookingByIdQuery;

import java.util.Optional;

public interface StorageBookingQueryService {
    Optional<StorageBooking> handle(GetStorageBookingByIdQuery query);
}
