package com.design.book_my_show.strategies;

import com.design.book_my_show.enums.SeatType;
import com.design.book_my_show.models.Booking;
import com.design.book_my_show.models.ShowSeat;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TheatreBasedStrategy extends PricingStrategy {

    @Override
    public Double calculatePrice(Booking booking, List<ShowSeat> showSeats) {
        double basePrice = showSeats.stream().mapToDouble(showSeat -> getBasePrice(showSeat.getSeat().getSeatType())).sum();

        return getFinalPrice(basePrice, showSeats, booking);

    }

    private double getFinalPrice(double basePrice, List<ShowSeat> showSeats, Booking booking) {
        // based on the theatre type we need to calculate the final price
        // based on the base price
        switch (booking.getShow().getHall().getHalltype()) {
            case IMAX -> {
                return basePrice * 1.5;
            }
            case PVR -> {
                return basePrice * 1.2;
            }
            case INOX -> {
                return basePrice * 1.8;
            }

        }
        throw new IllegalArgumentException("Invalid Hall Type : " + booking.getShow().getHall().getHalltype());
    }


}
