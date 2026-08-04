package com.design.book_my_show.exceptions;

public class MovieAlreadyExists extends RuntimeException {
    public MovieAlreadyExists(String name) {
        super("Movie already exists : "+name);
    }
}
