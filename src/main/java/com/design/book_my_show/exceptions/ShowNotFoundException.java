package com.design.book_my_show.exceptions;

public class ShowNotFoundException extends RuntimeException {
    public ShowNotFoundException(Long id) {
        super("Show not found for the id : "+id);
    }
}
