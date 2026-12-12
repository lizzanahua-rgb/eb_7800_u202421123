package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commands;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.enums.OrderStatus;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record CreateSupplyOrderCommand(
        Long id;
        Long stationId;
        String farmCode;
        WaterVolume requestedVolume;
        OrderStatus orderStatus;
        LocalDateTime requestedAt;) {
    public CreateSupplyOrderCommand {
        if (stationId == null || stationId.isBlank()) {
            throw new IllegalArgumentException("stationId cannot be null or blank");
        }
        if (farmCode == null || farmCode.isBlank()) {
            throw new IllegalArgumentException("farmCode cannot be null or blank");
        }
        if (requestedVolume == null) {
            throw new IllegalArgumentException("requestedVolume cannot be null");
        }
        if (orderStatus == null) {
            throw new IllegalArgumentException("orderStatus cannot be null");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("requestedAt cannot be null");
        }
    }

}
