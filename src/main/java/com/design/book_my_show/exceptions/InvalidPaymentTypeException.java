package com.design.book_my_show.exceptions;

public class InvalidPaymentTypeException extends RuntimeException {
    public InvalidPaymentTypeException(){
        super("Invalid Payment Type");
    }
}
