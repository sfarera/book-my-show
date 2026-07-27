package com.design.book_my_show.models;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity // City => city
// @Table(name = "cities") // helps to modify the name of the table
public class City extends BaseModel {

    private String name;
    @OneToMany
    private List<Theatre> theatres = new ArrayList<>();
}