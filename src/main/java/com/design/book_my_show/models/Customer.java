package com.design.book_my_show.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer extends BaseModel {
    // Customer -> full name , phone , city , email
    // User ->
    private String fullName;
    private String city;
    private String phoneNumber;
    private String email;
    @OneToOne
    private User user;
}


//Task : Create and Get APIs for  Movie , Show , Seat