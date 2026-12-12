package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commands;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects.WaterVolume;

public record CreateWaterStationCommand( Long id;
        Long stationCode;
        String locationCode;
        WaterVolume availableVolume;
        Boolean activeOrderId;) {
    public CreateWaterStationCommand {
        if (stationCode == null || stationCode.isBlank()) {
            throw new IllegalArgumentException("stationCode cannot be null or blank");
        }
        if (locationCode == null) {
            throw new IllegalArgumentException("locationCode cannot be null");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("availableVolume cannot be null");
        }
        if (activeOrderId == null) {
            throw new IllegalArgumentException("activeOrderId cannot be null");
        }
    }

}