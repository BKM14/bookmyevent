package com.bfhl.bookmyevent.util;

import com.bfhl.bookmyevent.exception.InvalidUuidException;

import java.util.UUID;

public class StringToUuid {

    public static UUID convertToUuidOrThrow(String id) {
        try {
            return UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            throw new InvalidUuidException();
        }
    }

}
