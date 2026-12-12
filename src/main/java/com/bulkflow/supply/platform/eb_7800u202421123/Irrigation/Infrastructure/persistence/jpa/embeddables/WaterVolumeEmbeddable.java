package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;



public class WaterVolumeEmbeddable {
    @Column(name = "amount", nullable = false)
    private Integer amount;

    @Column(name = "unit", nullable = false)
    private Integer unit;

    public WaterVolumeEmbeddable(Integer amount, Integer unit) {
        this.amount = amount;
        this.unit = unit;
    }

}
