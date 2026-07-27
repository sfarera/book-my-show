package com.design.book_my_show.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.util.Date;

@Getter
@MappedSuperclass  // This tells ORM Base model is the parent class of all of the entities
public abstract class BaseModel {  // common attributes for every model : to avoind dupplication, inconsistencies.
    // tomorrow if you want to add another common attribute, you just have to add in BaseModel
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This tells orm to use it as an ID  and generate it.
    private Long id;

    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

}