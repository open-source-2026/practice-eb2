package com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.u20241h037.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {

}
