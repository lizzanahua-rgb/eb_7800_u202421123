package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.repositories;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

public interface WaterStationRepository {

    Optional<WaterStation> findById(Long id);
    List<WaterStation> findAll();

    boolean existsByStationCode(Long stationCode);

    WaterStation save (WaterStation waterStation);


}
