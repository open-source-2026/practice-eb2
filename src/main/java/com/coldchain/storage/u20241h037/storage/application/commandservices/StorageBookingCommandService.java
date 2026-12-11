package com.coldchain.storage.u20241h037.storage.application.commandservices;

import com.coldchain.storage.u20241h037.shared.application.result.ApplicationError;
import com.coldchain.storage.u20241h037.shared.application.result.Result;
import com.coldchain.storage.u20241h037.storage.domain.model.commands.CreateStorageBookingCommand;

public interface StorageBookingCommandService {

    Result<Long, ApplicationError> createStorageBooking(CreateStorageBookingCommand command);
}
