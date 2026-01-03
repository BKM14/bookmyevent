package com.bfhl.bookmyevent.exception.show;

import java.util.UUID;

public class ShowNotFoundException extends RuntimeException{

    public ShowNotFoundException(UUID id) {
        super("Show: " + id + " not found.");
    }

}
