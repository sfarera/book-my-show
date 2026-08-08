package com.design.book_my_show.services;

import com.design.book_my_show.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

interface PaymentRepository extends JpaRepository<Payment, Long> {
}
