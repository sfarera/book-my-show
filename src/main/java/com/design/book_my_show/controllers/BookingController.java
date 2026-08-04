package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.CreateBookingDTO;
import com.design.book_my_show.models.Booking;
import com.design.book_my_show.services.BookingService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@AllArgsConstructor
@RequestMapping("/booking")
public class BookingController {
    private BookingService bookingService;

    @PostMapping
    public Booking createBooking(@RequestBody  CreateBookingDTO request){
// The booking DTO has a lot of things like customer , show  so we cannot transform it in controller
// we need the DB for that so we will simply pass it to service.
        return bookingService.createBooking(request);

    }
}
