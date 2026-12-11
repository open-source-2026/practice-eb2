package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Persistence representation for storage capacity.
 */
@Getter
@Setter
@Embeddable
public class StorageCapacityPersistenceEmbeddable {

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "unit")
    private String unit;

    // constructor without parameters

    public StorageCapacityPersistenceEmbeddable() {
    }

    // constructor with parameters

    public StorageCapacityPersistenceEmbeddable(BigDecimal amount, String unit) {
        this.amount = amount;
        this.unit = unit;
    }

}
