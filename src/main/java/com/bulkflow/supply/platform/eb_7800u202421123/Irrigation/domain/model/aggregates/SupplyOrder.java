package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.enums.OrderStatus;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects.WaterVolume;
import com.bulkflow.supply.platform.eb_7800u202421123.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private Long id;
    private Long stationId;
    private String farmCode;
    private WaterVolume requestedVolume;
    private OrderStatus orderStatus;
    private LocalDateTime requestedAt;


    public SupplyOrder(
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt
    ) {
        if (stationId == null) {
            throw new IllegalArgumentException("stationId cannot be null");
        }
        if (farmCode == null) {
            throw new IllegalArgumentException("farmCode cannot be null");
        }
        if (requestedVolume== null) {
            throw new IllegalArgumentException("requestedVolume cannot be null");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("requestedAt cannot be null");
        }
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order Status cannot be null");
        }

        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = orderStatus != null ? orderStatus : orderStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public SupplyOrder(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt
    ) {
        this(stationId, farmCode, requestedVolume, orderStatus, requestedAt);
        this.id = id;
    }

}
