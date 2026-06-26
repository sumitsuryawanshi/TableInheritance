package com.sumit.tableinheritance.TablePerClass;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "tpc_instructor")
public class Instructor extends User{
    private Double rating;
}
