package com.design.book_my_show.services;

import com.design.book_my_show.dtos.PaymentRequest;
import com.design.book_my_show.dtos.PaymentResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentService {
    private PaymentRepository paymentRepository;


    public PaymentResponse createPayment(PaymentRequest request) {
return null;
    }
}
