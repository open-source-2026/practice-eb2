package com.coldchain.storage.u20241h037.storage.application.internal.querieservices;

import com.coldchain.storage.u20241h037.storage.application.querieservices.ColdRoomQueryService;
import com.coldchain.storage.u20241h037.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.u20241h037.storage.domain.model.queries.GetAllColdRoomQuery;
import com.coldchain.storage.u20241h037.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {

    private final ColdRoomRepository coldRoomRepository;

    public ColdRoomQueryServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    /**
     * Handles the {@link GetAllColdRoomQuery} by retrieving all cold rooms from the repository.
     *
     * @param query the query to retrieve all cold rooms
     * @return a list of all cold rooms
     */
    @Override
    public List<ColdRoom> handle(GetAllColdRoomQuery query) {
        return coldRoomRepository.findAll();
    }

}
