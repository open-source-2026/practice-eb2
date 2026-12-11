package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {

}
