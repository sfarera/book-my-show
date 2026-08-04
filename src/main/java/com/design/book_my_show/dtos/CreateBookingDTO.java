package com.design.book_my_show.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Getter
public class CreateBookingDTO {
    private Long customerId;
    private Long showId;
    private List<Long> showSeatIds = new ArrayList<>();
}
