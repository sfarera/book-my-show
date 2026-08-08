package com.design.book_my_show.dtos;

import com.design.book_my_show.enums.PaymentMethodType;
import lombok.Data;

@Data
public class PaymentRequest {
    private Long bookingId;
    private PaymentMethodType paymentMethodType;
}
