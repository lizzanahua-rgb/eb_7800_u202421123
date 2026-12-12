package com.bulkflow.supply.platform.eb_7800u202421123.Irrigation.domain.exceptions;

import static java.lang.String.format;

public class VolumeException extends RuntimeException {
    public VolumeException(String value) {
        super(format("Volume request exceeded"));
    }

}