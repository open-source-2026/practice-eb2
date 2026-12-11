package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.converters;

import com.coldchain.storage.u20241h037.storage.domain.model.valueobjects.StorageCapacity;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts between the StorageCapacity value object and its database representation (Long).
 */
@Converter(autoApply = false)
public class StorageCapacityPersistenceConverter implements AttributeConverter<StorageCapacity, Long> {

    @Override
    public Long convertToDatabaseColumn(StorageCapacity attribute) {
        return attribute == null ? null : attribute.amount().longValue();
    }

    @Override
    public StorageCapacity convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new StorageCapacity(new java.math.BigDecimal(dbData));
    }
}
