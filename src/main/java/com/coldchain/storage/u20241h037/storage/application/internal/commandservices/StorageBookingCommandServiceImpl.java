package com.coldchain.storage.u20241h037.storage.application.internal.commandservices;

import com.coldchain.storage.u20241h037.shared.application.result.ApplicationError;
import com.coldchain.storage.u20241h037.shared.application.result.Result;
import com.coldchain.storage.u20241h037.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.u20241h037.storage.domain.model.commands.CreateStorageBookingCommand;
import com.coldchain.storage.u20241h037.storage.domain.repositories.StorageBookingRepository;
import org.springframework.stereotype.Service;

@Service
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {

    private final StorageBookingRepository storageBookingRepository;

    public StorageBookingCommandServiceImpl(StorageBookingRepository storageBookingRepository) {
        this.storageBookingRepository = storageBookingRepository;
    }

    /**
     * Creates a new storage booking based on the provided command.
     *
     * @param command the command containing the details for the new storage booking
     * @return a Result containing the ID of the created storage booking or an ApplicationError if creation fails
     */
    @Override
    public Result<Long, ApplicationError> createStorageBooking(CreateStorageBookingCommand command) {

        var storageBooking = new StorageBooking(command);

        try {
            storageBooking = storageBookingRepository.save(storageBooking);

        } catch ( Exception e) {
            return Result.failure(ApplicationError.unexpected("Error creating storage booking: " , e.getMessage()));
        }

        return Result.success(storageBooking.getId());
    }
}
