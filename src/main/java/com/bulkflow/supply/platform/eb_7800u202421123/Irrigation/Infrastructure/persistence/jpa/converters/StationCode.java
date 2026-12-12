package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Infrastructure.persistence.jpa.converters;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates.WaterStation;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class StationCode {
    @Override
    public String convertToDatabaseColumn(WaterStation attribute) {
        return attribute == null ? null : attribute.stationCode();
    }

    @Override
    public StationCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new StationCode(dbData);
    }
}
