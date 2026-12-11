package com.coldchain.storage.u20241h037.storage.domain.repositories;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomRepository {

    List<ColdRoom> findAll();

    ColdRoom save(ColdRoom coldRoom);
}
