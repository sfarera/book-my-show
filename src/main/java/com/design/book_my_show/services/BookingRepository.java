package com.design.book_my_show.services;

import com.design.book_my_show.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface BookingRepository extends JpaRepository<Booking, Long> {


}
