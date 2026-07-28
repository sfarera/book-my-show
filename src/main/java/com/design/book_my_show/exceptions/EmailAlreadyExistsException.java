package com.design.book_my_show.exceptions;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("The customer with the email "+email+" already exists");
    }
}
