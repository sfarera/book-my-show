package com.design.book_my_show.services;

import com.design.book_my_show.exceptions.MovieAlreadyExists;
import com.design.book_my_show.exceptions.MovieNotFoundException;
import com.design.book_my_show.models.Movie;
import com.design.book_my_show.repositories.MovieRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class MovieService {
private MovieRepository repository;
    public Movie getMovie(Long id) {
        return repository.findById(id)
                .orElseThrow(()-> new MovieNotFoundException(id));
    }


    public Movie createMovie(Movie movie) {
        Optional<Movie> movieExists = repository.findMovieByName(movie.getName());
        if (movieExists.isPresent()){
            throw new MovieAlreadyExists(movie.getName());
        }
       return repository.save(movie);
    }
    public Movie getMovieInternal(Long id) {
        return repository.findById(id)
                .orElse(null);
    }
}
