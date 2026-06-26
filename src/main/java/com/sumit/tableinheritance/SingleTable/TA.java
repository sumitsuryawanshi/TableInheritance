package com.sumit.tableinheritance.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "st_ta")
@DiscriminatorValue("TA")
public class TA extends User{
    private Integer helpRequest;
}
