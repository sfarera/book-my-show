package com.design.book_my_show.exceptions;

public class InvalidCustomerException extends RuntimeException {
    public InvalidCustomerException(){
        super("Email is mandatory");
    }
}
