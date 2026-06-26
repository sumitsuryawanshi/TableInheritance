package com.sumit.tableinheritance.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "st_instructor")
@DiscriminatorValue("Instructor")
public class Instructor extends User{

    private Double rating;
}
