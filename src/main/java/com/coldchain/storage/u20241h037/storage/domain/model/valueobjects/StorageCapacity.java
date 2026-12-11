package com.coldchain.storage.u20241h037.storage.domain.model.valueobjects;

import java.math.BigDecimal;

/**
 * Represents the storage capacity of a storage unit.
 */
public record StorageCapacity(
        BigDecimal amount
) {
    public StorageCapacity {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Storage capacity must be a non-negative value.");
        }
    }
}
