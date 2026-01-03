package com.bfhl.bookmyevent.exception.show;

import java.time.LocalDateTime;

public class ShowTimeInPastException extends RuntimeException{
    public ShowTimeInPastException(LocalDateTime localDateTime) {
        super(localDateTime + " is in the past.");
    }
}
