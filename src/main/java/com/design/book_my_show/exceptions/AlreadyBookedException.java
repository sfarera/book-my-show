package com.design.book_my_show.exceptions;

public class AlreadyBookedException extends RuntimeException {
    public AlreadyBookedException(String msg) {
        super (msg);
    }
}
