package models;

import lombok.Getter;

import java.util.Date;

@Getter
public abstract class BaseModel {  // common attributes for every model : to avoind dupplication, inconsistencies.
    // tomorrow if you want to add another common attribute, you just have to add in BaseModel
    private Long id;

    private Date createdAt;

    private Date updatedAt;

}