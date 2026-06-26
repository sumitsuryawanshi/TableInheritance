package com.sumit.tableinheritance.MappedSuperClass;

import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;

@Entity(name = "ms_mentor")
public class Mentor extends User{
    private String company;
}
