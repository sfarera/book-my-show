package com.design.book_my_show.dtos;

import com.design.book_my_show.enums.BookingStatus;
import com.design.book_my_show.enums.PaymentStatus;
import lombok.Data;

@Data
public class PaymentResponse {
    private Long paymentId;
    private Long bookingId;
    private PaymentStatus paymentStatus;
    private Double amount;
    private BookingStatus bookingStatus;
}
