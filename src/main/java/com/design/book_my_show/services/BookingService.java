package com.design.book_my_show.services;

import com.design.book_my_show.dtos.CreateBookingDTO;
import com.design.book_my_show.enums.BookingStatus;
import com.design.book_my_show.enums.SeatStatus;
import com.design.book_my_show.exceptions.AlreadyBookedException;
import com.design.book_my_show.models.Booking;
import com.design.book_my_show.models.Customer;
import com.design.book_my_show.models.Show;
import com.design.book_my_show.models.ShowSeat;
import com.design.book_my_show.strategies.PricingStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class BookingService {

    private final ShowService showService;
    private BookingRepository bookingRepository;
    private CustomerService customerService;
    private ShowSeatService showSeatService;
    // @Qualifier("SeatBasedPricingStrategy")  for selecting pearticular strategy we can use @Qualifier annotation
    private PricingStrategy pricingStrategy;

    // mutex, semaphores, locks these works as long as we have single instance
    // but lets say you have booking server running on multiple instances (distributed system)
    // so for this we put a lock on database
    // so we use transaction
    // if we put @Transactional on complete creatingBooking method then it will be slow we dont need everything in a transaction
    // find out critical section

    public Booking createBooking(CreateBookingDTO request) {
        //validate customer ID
        Customer customer = customerService.getCustomerInternal(request.getCustomerId());
        if (customer == null) {
            throw new NoSuchElementException("Customer does not exist : " + request.getCustomerId());
        }
        // validate show
        Show show = showService.getShowInternal(request.getShowId());
        if (show == null) {
            throw new NoSuchElementException("Show does not exist : " + request.getShowId());
        }
        List<ShowSeat> showSeats = lockSeats(request);

        // not critical section
        Booking booking = Booking.builder()
                .customer(customer)
                .show(show)
                .bookedAt(new Date())
                .status(BookingStatus.PENDING)
                .build();
//for amount we can use strategy pattern
        Double amount = pricingStrategy.calculatePrice(booking, showSeats);
        Booking withAmount = booking.toBuilder().amount(amount).build();
        // save the booking
        return bookingRepository.save(withAmount);
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public List<ShowSeat> lockSeats(CreateBookingDTO request) {
        // validate show seats
        // Critical section
        List<ShowSeat> showSeats = showSeatService.getShowSeats(request.getShowSeatIds());

        // check if they are available or not

        //Task 1:  Convert this to the streams
        //Technique 1  : Filter and getSize
        // Technique 2 : Check if every element is available or not
        // Critical section
      /*  for (ShowSeat showSeat : showSeats) {
            if (showSeat.getStatus() != SeatStatus.AVAILABLE) {
                throw new AlreadyBookedException(showSeat.getSeat().getId());
            }
        }*/
        if (!(showSeats.stream().allMatch(showSeat -> showSeat.getStatus() == SeatStatus.AVAILABLE))) {
            throw new AlreadyBookedException("One or more selected seats are not available");
        }

        // if available mark the seats to LOCKED
        // critical section
        List<ShowSeat> lockedSeats = showSeats.stream().map(seat -> seat.toBuilder()
                        .status(SeatStatus.LOCKED)
                        .build())
                .toList();
        // save the seats
        showSeatService.saveAll(lockedSeats);

        return showSeats;
    }
}
// Booking  - Seats -> Locked
//Payment - > Seats -> Booked - Booking-> Done