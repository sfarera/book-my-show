package com.design.book_my_show.services;

import com.design.book_my_show.models.Hall;
import com.design.book_my_show.repositories.HallRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class HallService {
    private SeatService seatService;
    private HallRepository hallRepository;


    public Hall getHallInternal(Long id) {
        return hallRepository.findById(id).orElse(null);
    }
}