package com.design.book_my_show.models;

import com.design.book_my_show.enums.Language;
import com.design.book_my_show.enums.MovieFeature;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel {
    private String name;
    private Double rating;

    @ElementCollection// for Collection which is not an entity
    @Enumerated
    private List<Language> languages = new ArrayList<>();

    @ElementCollection
    @Enumerated
    private List<MovieFeature> features = new ArrayList<>();
    @OneToMany(mappedBy = "movie")
    private List<Show> shows = new ArrayList<>();
}