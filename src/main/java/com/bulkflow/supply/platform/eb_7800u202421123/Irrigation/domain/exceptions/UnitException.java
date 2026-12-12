package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.exceptions;

import static java.lang.String.format;

public class UnitException extends RuntimeException {
    public UnitException(String value) {
        super(format("Unit no coincides with available volume"));
    }

}
