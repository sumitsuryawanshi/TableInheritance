package com.sumit.tableinheritance.MappedSuperClass;

import jakarta.persistence.Entity;

@Entity(name = "ms_instructor")
public class Instructor extends User{
    private Double rating;
}
