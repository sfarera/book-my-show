package com.design.book_my_show.strategies;

import com.design.book_my_show.enums.SeatType;
import com.design.book_my_show.models.Booking;
import com.design.book_my_show.models.ShowSeat;

import java.util.List;

public abstract class PricingStrategy {
    public abstract Double calculatePrice(Booking booking, List<ShowSeat> showSeats);

    public static double getBasePrice(SeatType seatType) {
        switch (seatType) {
            case SILVER -> {
                return 250.0;
            }
            case GOLD -> {
                return 500.0;
            }
            case PLATINUM -> {
                return 1000.0;
            }
            case VIP -> {
                return 2000.0;
            }
        }
        throw new IllegalArgumentException("Invalid Seat Type : " + seatType);

    }
}