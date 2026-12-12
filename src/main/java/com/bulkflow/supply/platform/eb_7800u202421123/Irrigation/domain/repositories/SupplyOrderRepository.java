package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.repositories;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates.SupplyOrder;


import java.util.List;
import java.util.Optional;

public interface SupplyOrderRepository {
    Optional<SupplyOrder> findById(Long id);
    List<SupplyOrder> findAll();

    boolean existsByStationId(Long stationId);

    SupplyOrder save (SupplyOrder supplyOrder);


}
