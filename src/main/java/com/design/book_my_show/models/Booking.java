package com.design.book_my_show.models;

import com.design.book_my_show.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Booking extends BaseModel {

    @ManyToOne
    private User user;
    @ManyToOne
    private Show show;

    @ManyToMany
    private List<ShowSeat> seats = new ArrayList<>();

    private Double amount;
    @CreatedDate
    private Date bookedAt;

    @Enumerated
    private BookingStatus status;
    @OneToMany
    private List<Payment> payments = new ArrayList<>();
}