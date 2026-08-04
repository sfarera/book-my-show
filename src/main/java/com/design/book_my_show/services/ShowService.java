package com.design.book_my_show.services;

import com.design.book_my_show.dtos.CreateShowRequest;
import com.design.book_my_show.enums.SeatStatus;
import com.design.book_my_show.exceptions.ShowNotFoundException;
import com.design.book_my_show.models.*;
import com.design.book_my_show.repositories.ShowRepository;
import com.design.book_my_show.strategies.PricingStrategy;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class ShowService {
    private ShowRepository repository;
    private MovieService movieService;
    private HallService hallService;
    private SeatService seatService;
    private ShowSeatService showSeatService;
    public Show getShow(Long id) {
        return repository.findById((id))
                .orElseThrow(()-> new ShowNotFoundException(id));
    }

    public Show createShow(CreateShowRequest request) {
        //validate hall
        Hall hall =hallService.getHallInternal(request.getHallId());
        if (hall==null){
            throw new NoSuchElementException("Hall does not exists");
        }
        // The concept of internal method
        // we want the calling service to handle the exception
        // (for service to service communication)

        // Validate movie
        Movie movie = movieService.getMovieInternal(request.getMovieId());
        if (movie==null){
            throw new NoSuchElementException("Movie not found exception");
        }
        //--persist the show

        Show show = transform(request, hall,movie);

        //persist the show seats
        // for show seats we need the list of seats (which we can get by hall id (each hall has seats))
        List<Seat> seats = seatService.getAll(request.getHallId());

        // below is a map operation as as functional point of view
        List<ShowSeat> showSeats = seats.stream().map(
                seat->ShowSeat.builder()
                        .seat(seat)
                        .show(show)
                        .status(SeatStatus.AVAILABLE)
                        .build()
        ).toList();
        showSeatService.create(showSeats);
        return repository.save(show.toBuilder().showSeats(showSeats).build());
    }

    private Show transform(CreateShowRequest request , Hall hall , Movie  movie) {
        return new Show().toBuilder()
                .movie(movie)
                .startTime(request.getStartTime())
                .hall(hall)
                .language(request.getLanguage())
                .build();
    }

    public Show getShowInternal(Long showId) {
        return repository.findById(showId)
                .orElse(null);
    }
}
