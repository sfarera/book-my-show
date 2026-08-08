package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.PaymentRequest;
import com.design.book_my_show.dtos.PaymentResponse;
import com.design.book_my_show.enums.PaymentMethodType;
import com.design.book_my_show.exceptions.InvalidBookingIdException;
import com.design.book_my_show.exceptions.InvalidPaymentTypeException;
import com.design.book_my_show.services.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@AllArgsConstructor
public class PaymentController {
    private PaymentService paymentService;

        PaymentResponse createPayment(@RequestBody PaymentRequest request){
            validate(request);
            return paymentService.createPayment(request);
        }

    private void validate(PaymentRequest request) {
            if (request.getBookingId()==null){
                throw new InvalidBookingIdException();
            }
            PaymentMethodType paymentMethodType =  request.getPaymentMethodType();
        if (paymentMethodType!= PaymentMethodType.CARD &&  paymentMethodType!= PaymentMethodType.UPI &&  paymentMethodType!=PaymentMethodType.NET_BANKING){
            throw new InvalidPaymentTypeException();
        }
    }
}
