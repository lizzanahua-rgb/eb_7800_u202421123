package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commandservices;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commands.CreateWaterStationCommand;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates.WaterStation;
import com.bulkflow.supply.platform.eb_7800u202421123.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb_7800u202421123.shared.application.result.Result;

public class WaterStationCommandService {
    Result<WaterStation, ApplicationError> handle(CreateWaterStationCommand command) {
        return null;
    }
}
