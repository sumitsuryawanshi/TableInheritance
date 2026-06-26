package com.sumit.tableinheritance.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "st_mentor")
@DiscriminatorValue("Mentor")
public class Mentor extends User{
    private String company;
}
