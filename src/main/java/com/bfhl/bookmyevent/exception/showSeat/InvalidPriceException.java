package com.bfhl.bookmyevent.exception.showSeat;

import java.math.BigDecimal;

public class InvalidPriceException extends RuntimeException{
    public InvalidPriceException(BigDecimal price) {
        super("Invalid price: " + price + " provided.");
    }
}
