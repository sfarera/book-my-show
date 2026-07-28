package com.design.book_my_show.models;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@MappedSuperclass  // This tells ORM Base model is the parent class of all of the entities
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseModel {  // common attributes for every model : to avoind dupplication, inconsistencies.
    // tomorrow if you want to add another common attribute, you just have to add in BaseModel
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This tells orm to use it as an ID  and generate it.
    private Long id;

    @CreatedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date createdAt;
    @LastModifiedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date updatedAt;

}