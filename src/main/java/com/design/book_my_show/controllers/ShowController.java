package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.CreateShowRequest;
import com.design.book_my_show.models.Show;
import com.design.book_my_show.services.MovieService;
import com.design.book_my_show.services.ShowService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/show")
@AllArgsConstructor
public class ShowController {
    private ShowService showService;

    @GetMapping("/{id}")
    public Show getShow(@PathVariable Long id){
        return showService.getShow(id);
    }

    @PostMapping
    public Show creteShow(CreateShowRequest request){
     return showService.createShow(request);
    }


}
