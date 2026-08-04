package com.design.book_my_show.dtos;

import com.design.book_my_show.enums.Language;
import lombok.Getter;

import java.util.Date;
@Getter
public class CreateShowRequest {
    private Date startTime;
    private Language language;
    private Long movieId;
    private Long hallId;

}
