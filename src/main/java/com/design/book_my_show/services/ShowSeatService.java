package com.design.book_my_show.services;

import com.design.book_my_show.models.ShowSeat;
import com.design.book_my_show.repositories.ShowSeatRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ShowSeatService {

    private ShowSeatRepository repository;

    public void create(List<ShowSeat> showSeats) {
       repository.saveAll(showSeats);
    }

    public List<ShowSeat>getShowSeats(List<Long> ids){
        return repository.findAllById(ids);
    }

    public void saveAll(List<ShowSeat> lockedSeats) {
        repository.saveAll(lockedSeats);
    }
}
