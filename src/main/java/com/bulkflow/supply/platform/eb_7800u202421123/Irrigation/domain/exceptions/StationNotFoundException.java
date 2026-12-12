package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.exceptions;

import static java.lang.String.format;

public class StationNotFoundException extends RuntimeException {
    public StationNotFoundException(String value) {
             super(format("Station not found"));
    }

}
