package com.design.book_my_show.exceptions;

public class SeatNotFoundException extends  RuntimeException {
    public SeatNotFoundException(Long id) {
        super("Seat not found for the id : "+id);
    }
}
