package com.design.book_my_show.strategies;


import com.design.book_my_show.models.Booking;
import com.design.book_my_show.models.ShowSeat;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

//Task 2 : create another strategy movie, theatre , features
// Task 3 ; implement payment flow
@Component
@Primary
public class SeatBasedPricingStrategy extends PricingStrategy {
    @Override
    public Double calculatePrice(Booking booking, List<ShowSeat> showSeats) {
        // iterate over show seats
        // for each show seat -> get the price
        // add all prices

        // 1000.0 , 500.0, 250.0
        return showSeats.stream().mapToDouble(
                showSeat -> getBasePrice(showSeat.getSeat().getSeatType())  // here it is a double stream
        ).sum();

    }
    // Move this to Databse
    // Seat Type to price mapping (or theatre_id , seat type => price)

}
