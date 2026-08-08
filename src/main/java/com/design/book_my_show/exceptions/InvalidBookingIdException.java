package com.design.book_my_show.exceptions;

public class InvalidBookingIdException extends RuntimeException {
    public InvalidBookingIdException(){
        super("Invalid booking ID provided");
    }
}
