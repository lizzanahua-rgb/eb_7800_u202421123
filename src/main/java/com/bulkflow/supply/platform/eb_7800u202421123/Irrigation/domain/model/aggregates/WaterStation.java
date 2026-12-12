package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.enums.OrderStatus;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public class WaterStation {
    private Long id;
    private Long stationCode;
    private String locationCode;
    private WaterVolume availableVolume;
    private Boolean activeOrderId;


    public WaterStation(
            Long stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Boolean activeOrderId
    ) {
        if (stationCode == null) {
            throw new IllegalArgumentException("stationCode cannot be null");
        }
        if (locationCode == null) {
            throw new IllegalArgumentException("locationCode cannot be null");
        }
        if (availableVolume== null) {
            throw new IllegalArgumentException("availableVolume cannot be null");
        }
        if (activeOrderId == null) {
            throw new IllegalArgumentException("activeOrderId cannot be null");
        }

        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
    }



    public WaterStation(
            Long id,
            Long stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Boolean activeOrderId
    ) {
        this(stationCode, locationCode, availableVolume, activeOrderId);
        this.id = id;
    }
}
