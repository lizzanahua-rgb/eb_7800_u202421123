package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.valueobjects;

public record WaterVolume(String value) {
    private static Integer amount;
    private static Integer unit;

    public WaterVolume {
              if (value == null) {
                 throw new IllegalArgumentException(" Water Volume cannot be null");
              }
    }
}