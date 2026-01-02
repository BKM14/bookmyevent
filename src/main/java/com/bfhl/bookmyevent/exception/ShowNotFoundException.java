package com.bfhl.bookmyevent.exception;

import java.util.UUID;

public class ShowNotFoundException extends RuntimeException{

    public ShowNotFoundException(UUID id) {
        super("Show: " + id + " not found.");
    }

}
