package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.CreateMovieDTO;
import com.design.book_my_show.models.Movie;
import com.design.book_my_show.services.MovieService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/movie")
public class MovieController {
    private MovieService service;
    @GetMapping("/{id}")
    Movie getMovie(@PathVariable Long id){
            return service.getMovie(id);
    }

    // POSt mapping with request body
    @PostMapping
    Movie createMovie(@RequestBody CreateMovieDTO request){
        return service.createMovie(request.toMovie());
    }

}
