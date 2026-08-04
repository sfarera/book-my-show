/*
package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.SeatPosition;
import com.design.book_my_show.models.Seat;
import com.design.book_my_show.services.SeatService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/seat")
public class SeatController {

    private SeatService seatService;

    @GetMapping("/{id}")
    public Seat getSeat(@PathVariable Long id ){
        return seatService.getSeat(id);
    }

    @PostMapping
    public Seat createSeat(SeatPosition request){

    }

}
*/
