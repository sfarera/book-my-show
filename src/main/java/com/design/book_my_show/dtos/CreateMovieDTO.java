package com.design.book_my_show.dtos;

import com.design.book_my_show.enums.Language;
import com.design.book_my_show.enums.MovieFeature;
import com.design.book_my_show.models.Movie;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class CreateMovieDTO {
    private String name;
    private Double rating;
    private List<Language> languages = new ArrayList<>();
    private List<MovieFeature> features = new ArrayList<>();


    // When you create the movie , do you know the shows ? NO
    // you don't need the shows when you create the movie.
    // After creating the movie we can add shows



// A lot of times we might no be able to add the transformation in the DTO itself
    // we might require databse ids and all , but here we can add a transformation in the DTO itself

    public Movie toMovie(){
        return Movie.builder()
                .name(this.name)
                .features(this.features)
                .languages(this.languages)
                .rating(this.rating)
                .build();
    }

}
