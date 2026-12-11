package com.coldchain.storage.u20241h037.storage.application.querieservices;

import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetAllColdRoomQuery;

import java.util.List;

public interface ColdRoomQueryService {

    /**
     * Handles the GetAllColdRoomQuery and retrieves a list of all cold rooms.
     *
     * @param query the query to retrieve all cold rooms
     * @return a list of ColdRoom objects
     */
    List<ColdRoom> handle(GetAllColdRoomQuery query);
}
