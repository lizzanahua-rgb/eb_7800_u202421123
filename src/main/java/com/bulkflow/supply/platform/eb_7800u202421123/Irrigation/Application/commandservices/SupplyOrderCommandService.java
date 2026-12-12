package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commandservices;

import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.Application.commands.CreateSupplyOrderCommand;
import com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.model.aggregates.SupplyOrder;
import com.bulkflow.supply.platform.eb_7800u202421123.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb_7800u202421123.shared.application.result.Result;

public class SupplyOrderCommandService {
    Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command) {
        return null;
    }
}
